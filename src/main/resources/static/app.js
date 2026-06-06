// async function saveRule() {
//
//     const rule = {
//
//         ruleName:
//         document.getElementById(
//             "ruleName").value,
//
//         algorithm:
//         document.getElementById(
//             "algorithm").value,
//
//         limitCount:
//             parseInt(
//                 document.getElementById(
//                     "limitCount").value),
//
//         windowSeconds:
//             parseInt(
//                 document.getElementById(
//                     "windowSeconds").value)
//     };
//
//     await fetch("/api/rules", {
//
//         method: "POST",
//
//         headers: {
//             "Content-Type":
//                 "application/json"
//         },
//
//         body: JSON.stringify(rule)
//     });
//
//     loadRules();
// }
//
// async function loadRules() {
//
//     const response =
//         await fetch("/api/rules");
//
//     const rules =
//         await response.json();
//
//     let html = "";
//
//     rules.forEach(rule => {
//
//         html += `
//             <li>
//                 ${rule.ruleName}
//             </li>
//         `;
//     });
//
//
//     document.getElementById(
//         "ruleList").innerHTML = html;
// }
//
// loadRules();


/* ============================================================
   RATELIMIT SHIELD — Shared JS
   All API wrappers + UI utilities
   ============================================================ */

'use strict';

/* ── API Base ─────────────────────────────────────────────── */
const API = {
    get: async (path) => {
        const r = await fetch('/api' + path);
        if (!r.ok) throw new Error(`HTTP ${r.status}`);
        return r.json();
    },
    post: async (path, body) => {
        const r = await fetch('/api' + path, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(body)
        });
        if (!r.ok) throw new Error(`HTTP ${r.status}`);
        return r.json();
    }
};

/* ── Endpoints ───────────────────────────────────────────── */
const Endpoints = {
    analytics:     () => API.get('/analytics'),
    topUsers:      () => API.get('/analytics/top-users'),
    topIps:        () => API.get('/analytics/top-ips'),
    algorithms:    () => API.get('/analytics/algorithms'),
    recentLogs:    () => API.get('/analytics/recent'),
    logs:          () => API.get('/logs'),
    users:         () => API.get('/users'),
    createUser:    (d) => API.post('/users', d),
    rules:         () => API.get('/rules'),
    createRule:    (d) => API.post('/rules', d),
    endpointRules: () => API.get('/endpoint-rules'),
    createEndpointRule: (d) => API.post('/endpoint-rules', d),
    accessControl: () => API.get('/access-control'),
    createAccess:  (d) => API.post('/access-control', d),
    dynamicRule:   (uid) => API.get('/dynamic-rules/' + uid),
    assignRule:    (d)   => API.post('/dynamic-rules/assign', d),
    simulate:      (d)   => API.post('/simulate', d),
    rateLimitCheck: (uid) => fetch('/api/rate-limit/' + uid).then(r => r.text()),
    slidingCheck:   (uid) => fetch('/api/sliding/' + uid).then(r => r.text()),
    ipCheck:        ()    => API.get('/ip-limit')
};

/* ── Toast ───────────────────────────────────────────────── */
function toast(msg, type = 'success') {
    let container = document.getElementById('toast-container');
    if (!container) {
        container = Object.assign(document.createElement('div'), {
            id: 'toast-container', className: 'toast-container'
        });
        document.body.appendChild(container);
    }
    const icons = {
        success: `<svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.5"><polyline points="20 6 9 17 4 12"/></svg>`,
        danger:  `<svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.5"><circle cx="12" cy="12" r="10"/><line x1="15" y1="9" x2="9" y2="15"/><line x1="9" y1="9" x2="15" y2="15"/></svg>`,
        warning: `<svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.5"><path d="M10.29 3.86L1.82 18a2 2 0 001.71 3h16.94a2 2 0 001.71-3L13.71 3.86a2 2 0 00-3.42 0z"/><line x1="12" y1="9" x2="12" y2="13"/><line x1="12" y1="17" x2="12.01" y2="17"/></svg>`
    };
    const el = document.createElement('div');
    el.className = `toast ${type}`;
    el.innerHTML = `<span class="toast-icon">${icons[type] || icons.success}</span>${msg}`;
    container.appendChild(el);
    setTimeout(() => {
        el.style.animation = 'toast-out 250ms ease-in both';
        setTimeout(() => el.remove(), 250);
    }, 3200);
}

/* ── Counter Animations ──────────────────────────────────── */
function animateCount(el, target, duration = 800) {
    const start = performance.now();
    const from = parseInt(el.textContent.replace(/[^0-9]/g, '')) || 0;
    const step = (ts) => {
        const prog = Math.min((ts - start) / duration, 1);
        const ease = prog < 0.5 ? 2 * prog * prog : -1 + (4 - 2 * prog) * prog;
        el.textContent = Math.floor(from + (target - from) * ease).toLocaleString();
        if (prog < 1) requestAnimationFrame(step);
    };
    requestAnimationFrame(step);
}

/* ── Sidebar active state ────────────────────────────────── */
function initSidebar() {
    const path = window.location.pathname.replace('/', '') || 'dashboard.html';
    document.querySelectorAll('.nav-item').forEach(el => {
        const href = el.getAttribute('href') || '';
        if (href && path.includes(href)) {
            el.classList.add('active');
        }
    });
}

/* ── Format helpers ──────────────────────────────────────── */
function fmtTime(iso) {
    if (!iso) return '—';
    const d = new Date(iso);
    return d.toLocaleTimeString('en-GB', { hour: '2-digit', minute: '2-digit', second: '2-digit' });
}

function fmtAlgo(algo) {
    const map = {
        'TOKEN_BUCKET':   'Token Bucket',
        'SLIDING_WINDOW': 'Sliding Window',
        'IP_LIMIT':       'IP Limit',
        'UNKNOWN':        'Unknown'
    };
    return map[algo] || (algo || 'Unknown');
}

function fmtDate(iso) {
    if (!iso) return '—';
    return new Date(iso).toLocaleDateString('en-GB', { day: '2-digit', month: 'short', year: 'numeric' });
}

function algoColor(algo) {
    const map = {
        'TOKEN_BUCKET':   '#22C55E',
        'SLIDING_WINDOW': '#3B82F6',
        'IP_LIMIT':       '#F59E0B',
    };
    return map[(algo || '').toUpperCase()] || '#94A3B8';
}

/* ── Chip HTML ───────────────────────────────────────────── */
function statusChip(status) {
    const s = (status || '').toUpperCase();
    if (s === 'ALLOWED') return `<span class="chip allowed"><span class="chip-dot"></span>Allowed</span>`;
    if (s === 'BLOCKED') return `<span class="chip blocked"><span class="chip-dot"></span>Blocked</span>`;
    if (s === 'WHITELIST') return `<span class="chip info"><span class="chip-dot"></span>Whitelist</span>`;
    if (s === 'BLACKLIST') return `<span class="chip blocked"><span class="chip-dot"></span>Blacklist</span>`;
    return `<span class="chip neutral"><span class="chip-dot"></span>${status || '—'}</span>`;
}

/* ── Modal helpers ───────────────────────────────────────── */
function openModal(id) {
    const el = document.getElementById(id);
    if (el) el.classList.add('open');
}

function closeModal(id) {
    const el = document.getElementById(id);
    if (el) el.classList.remove('open');
}

/* ── Loading state ───────────────────────────────────────── */
function setLoading(el, isLoading, text = 'Loading…') {
    if (!el) return;
    if (isLoading) {
        el._origHTML = el.innerHTML;
        el.disabled = true;
        el.innerHTML = `<span style="opacity:.6">${text}</span>`;
    } else {
        el.disabled = false;
        if (el._origHTML) el.innerHTML = el._origHTML;
    }
}

/* ── Sidebar HTML builder ────────────────────────────────── */
function buildSidebar(activePage) {
    const navItems = [
        { href: 'dashboard.html',       icon: 'grid',         label: 'Dashboard',       section: 'OVERVIEW' },
        { href: 'live-traffic.html',    icon: 'activity',     label: 'Live Traffic',    section: null, badge: 'LIVE', badgeClass: 'green' },
        { href: 'analytics.html',       icon: 'chart-line',   label: 'Analytics',       section: null },
        { href: 'rules.html',           icon: 'shield-check', label: 'Rules',           section: 'MANAGEMENT' },
        { href: 'endpoint-rules.html',  icon: 'api',          label: 'Endpoint Rules',  section: null },
        { href: 'users.html',           icon: 'users',        label: 'Users',           section: null },
        { href: 'access-control.html',  icon: 'lock',         label: 'Access Control',  section: null },
        { href: 'simulator.html',       icon: 'test-pipe',    label: 'Simulator',       section: 'TOOLS' },
        { href: 'logs.html',            icon: 'list-details',  label: 'Request Logs',   section: null },
    ];

    const svgIcons = {
        'grid': `<svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.8" stroke-linecap="round" stroke-linejoin="round"><rect x="3" y="3" width="7" height="7"/><rect x="14" y="3" width="7" height="7"/><rect x="14" y="14" width="7" height="7"/><rect x="3" y="14" width="7" height="7"/></svg>`,
        'activity': `<svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.8" stroke-linecap="round" stroke-linejoin="round"><polyline points="22 12 18 12 15 21 9 3 6 12 2 12"/></svg>`,
        'chart-line': `<svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.8" stroke-linecap="round" stroke-linejoin="round"><line x1="18" y1="20" x2="18" y2="10"/><line x1="12" y1="20" x2="12" y2="4"/><line x1="6" y1="20" x2="6" y2="14"/><line x1="2" y1="20" x2="22" y2="20"/></svg>`,
        'shield-check': `<svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.8" stroke-linecap="round" stroke-linejoin="round"><path d="M12 22s8-4 8-10V5l-8-3-8 3v7c0 6 8 10 8 10z"/><polyline points="9 12 11 14 15 10"/></svg>`,
        'api': `<svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.8" stroke-linecap="round" stroke-linejoin="round"><rect x="2" y="6" width="20" height="12" rx="2"/><path d="M12 12h.01"/><path d="M7 12h.01"/><path d="M17 12h.01"/></svg>`,
        'users': `<svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.8" stroke-linecap="round" stroke-linejoin="round"><path d="M17 21v-2a4 4 0 0 0-4-4H5a4 4 0 0 0-4 4v2"/><circle cx="9" cy="7" r="4"/><path d="M23 21v-2a4 4 0 0 0-3-3.87"/><path d="M16 3.13a4 4 0 0 1 0 7.75"/></svg>`,
        'lock': `<svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.8" stroke-linecap="round" stroke-linejoin="round"><rect x="3" y="11" width="18" height="11" rx="2" ry="2"/><path d="M7 11V7a5 5 0 0 1 10 0v4"/></svg>`,
        'test-pipe': `<svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.8" stroke-linecap="round" stroke-linejoin="round"><path d="M20.24 12.24a6 6 0 0 0-8.49-8.49L5 10.5V19h8.5z"/><line x1="16" y1="8" x2="2" y2="22"/><line x1="17.5" y1="15" x2="9" y2="15"/></svg>`,
        'list-details': `<svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.8" stroke-linecap="round" stroke-linejoin="round"><line x1="8" y1="6" x2="21" y2="6"/><line x1="8" y1="12" x2="21" y2="12"/><line x1="8" y1="18" x2="21" y2="18"/><line x1="3" y1="6" x2="3.01" y2="6"/><line x1="3" y1="12" x2="3.01" y2="12"/><line x1="3" y1="18" x2="3.01" y2="18"/></svg>`,
    };

    let html = '';
    let lastSection = '';

    navItems.forEach(item => {
        if (item.section && item.section !== lastSection) {
            html += `<div class="nav-section-label">${item.section}</div>`;
            lastSection = item.section;
        }
        const isActive = activePage && item.href.includes(activePage);
        const badge = item.badge ? `<span class="nav-badge ${item.badgeClass || ''}">${item.badge}</span>` : '';
        html += `
      <a href="${item.href}" class="nav-item ${isActive ? 'active' : ''}">
        <span class="nav-icon">${svgIcons[item.icon] || ''}</span>
        ${item.label}${badge}
      </a>`;
    });

    return `
    <aside class="sidebar">
      <div class="sidebar-logo">
        <div class="logo-icon">
          <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.2" stroke-linecap="round" stroke-linejoin="round">
            <path d="M12 22s8-4 8-10V5l-8-3-8 3v7c0 6 8 10 8 10z"/>
            <path d="M9 12l2 2 4-4"/>
          </svg>
        </div>
        <span class="logo-text">RateShield</span>
        <span class="logo-badge">PRO</span>
      </div>
      <nav class="sidebar-nav">${html}</nav>
      <div class="sidebar-footer">
        <div class="sidebar-user">
          <div class="user-avatar">AD</div>
          <div class="user-info">
            <div class="user-name">Admin</div>
            <div class="user-role">Super Admin</div>
          </div>
          <svg width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="#94A3B8" stroke-width="1.8"><circle cx="12" cy="12" r="3"/><path d="M19.4 15a1.65 1.65 0 0 0 .33 1.82l.06.06a2 2 0 0 1-2.83 2.83l-.06-.06a1.65 1.65 0 0 0-1.82-.33 1.65 1.65 0 0 0-1 1.51V21a2 2 0 0 1-4 0v-.09A1.65 1.65 0 0 0 9 19.4a1.65 1.65 0 0 0-1.82.33l-.06.06a2 2 0 0 1-2.83-2.83l.06-.06A1.65 1.65 0 0 0 4.68 15a1.65 1.65 0 0 0-1.51-1H3a2 2 0 0 1 0-4h.09A1.65 1.65 0 0 0 4.6 9a1.65 1.65 0 0 0-.33-1.82l-.06-.06a2 2 0 0 1 2.83-2.83l.06.06A1.65 1.65 0 0 0 9 4.68a1.65 1.65 0 0 0 1-1.51V3a2 2 0 0 1 4 0v.09a1.65 1.65 0 0 0 1 1.51 1.65 1.65 0 0 0 1.82-.33l.06-.06a2 2 0 0 1 2.83 2.83l-.06.06A1.65 1.65 0 0 0 19.4 9a1.65 1.65 0 0 0 1.51 1H21a2 2 0 0 1 0 4h-.09a1.65 1.65 0 0 0-1.51 1z"/></svg>
        </div>
      </div>
    </aside>`;
}

/* ── Header HTML builder ─────────────────────────────────── */
function buildHeader(title, subtitle = '') {
    return `
    <header class="top-header">
      <div>
        <div class="page-title">${title}</div>
        ${subtitle ? `<div class="page-subtitle">${subtitle}</div>` : ''}
      </div>
      <div class="header-spacer"></div>
      <div class="search-bar">
        <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="11" cy="11" r="8"/><line x1="21" y1="21" x2="16.65" y2="16.65"/></svg>
        <input type="text" placeholder="Search anything…" />
      </div>
      <div class="header-actions">
        <div class="status-badge">
          <span class="pulse-dot"></span>
          All Systems Operational
        </div>
        <button class="icon-btn" title="Notifications">
          <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.8" stroke-linecap="round" stroke-linejoin="round"><path d="M18 8A6 6 0 0 0 6 8c0 7-3 9-3 9h18s-3-2-3-9"/><path d="M13.73 21a2 2 0 0 1-3.46 0"/></svg>
          <span class="notif-dot"></span>
        </button>
        <button class="icon-btn" title="Refresh" onclick="window.location.reload()">
          <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.8" stroke-linecap="round" stroke-linejoin="round"><polyline points="1 4 1 10 7 10"/><path d="M3.51 15a9 9 0 1 0 .49-3.87"/></svg>
        </button>
      </div>
    </header>`;
}

/* ── Init all pages ──────────────────────────────────────── */
document.addEventListener('DOMContentLoaded', () => {
    initSidebar();
});