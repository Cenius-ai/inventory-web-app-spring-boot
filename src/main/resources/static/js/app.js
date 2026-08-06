/* === Inventory App Theme Toggle ===
   Handles dark/light mode switching, localStorage persistence,
   and dynamic icon/aria updates.
   ================================= */

(function () {
  'use strict';

  var THEME_KEY = 'theme';

  function getStoredTheme() {
    try {
      return localStorage.getItem(THEME_KEY);
    } catch (e) {
      return null;
    }
  }

  function getPreferredTheme() {
    var stored = getStoredTheme();
    if (stored === 'dark' || stored === 'light') {
      return stored;
    }
    return window.matchMedia && window.matchMedia('(prefers-color-scheme: dark)').matches ? 'dark' : 'light';
  }

  function applyTheme(theme) {
    if (theme === 'dark') {
      document.body.classList.add('dark-mode');
    } else {
      document.body.classList.remove('dark-mode');
    }
    updateToggleButton(theme);
  }

  function updateToggleButton(theme) {
    var toggleBtn = document.getElementById('theme-toggle');
    if (!toggleBtn) return;

    var iconSpan = toggleBtn.querySelector('.theme-toggle-icon');
    var textSpan = toggleBtn.querySelector('.theme-toggle-text');

    var isDark = theme === 'dark';
    if (iconSpan) {
      iconSpan.textContent = isDark ? '☀️' : '🌙';
    }
    if (textSpan) {
      textSpan.textContent = isDark ? 'Light' : 'Dark';
    }
    var nextThemeLabel = isDark ? 'Switch to light mode' : 'Switch to dark mode';
    toggleBtn.setAttribute('aria-label', nextThemeLabel);
    toggleBtn.setAttribute('title', nextThemeLabel);
  }

  // Sync theme immediately if body is ready
  if (document.body) {
    applyTheme(getPreferredTheme());
  }

  document.addEventListener('DOMContentLoaded', function () {
    var activeTheme = getPreferredTheme();
    applyTheme(activeTheme);

    var toggleBtn = document.getElementById('theme-toggle');
    if (toggleBtn) {
      toggleBtn.addEventListener('click', function () {
        var currentIsDark = document.body.classList.contains('dark-mode');
        var newTheme = currentIsDark ? 'light' : 'dark';
        try {
          localStorage.setItem(THEME_KEY, newTheme);
        } catch (e) {
          // Fallback if localStorage is restricted
        }
        applyTheme(newTheme);
      });
    }
  });

  // Listen for system theme changes when no explicit localStorage preference is set
  if (window.matchMedia) {
    window.matchMedia('(prefers-color-scheme: dark)').addEventListener('change', function (e) {
      if (!getStoredTheme()) {
        applyTheme(e.matches ? 'dark' : 'light');
      }
    });
  }
})();
