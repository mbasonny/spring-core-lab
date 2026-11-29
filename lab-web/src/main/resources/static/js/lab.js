/* Spring Core Lab — interactive explorer (vanilla JS, no build step). */
(function () {
  'use strict';

  var root = document.querySelector('main.lab');
  if (!root) { return; }
  var api = root.getAttribute('data-api') || '/api';
  var current = null;

  function $(id) { return document.getElementById(id); }

  function el(tag, attrs, text) {
    var node = document.createElement(tag);
    Object.keys(attrs || {}).forEach(function (k) { node.setAttribute(k, attrs[k]); });
    if (text !== undefined) { node.textContent = text; }
    return node;
  }

  function getJson(url, options) {
    return fetch(url, options).then(function (res) {
      return res.json().catch(function () { return {}; }).then(function (body) {
        if (!res.ok) {
          var err = new Error(body.message || ('HTTP ' + res.status));
          err.details = body.details || [];
          throw err;
        }
        return body;
      });
    });
  }

  function renderParams(params) {
    var box = $('ex-params');
    box.textContent = '';
    if (!params.length) {
      box.appendChild(el('p', { 'class': 'muted', style: 'margin:0;flex:1 1 100%' }, 'This exercise has no input: just run it.'));
      return;
    }
    params.forEach(function (p) {
      var field = el('div', { 'class': 'field' });
      var id = 'param-' + p.name;
      field.appendChild(el('label', { 'for': id }, p.label));
      var input;
      if (p.choice) {
        input = el('select', { id: id, name: p.name });
        p.choices.forEach(function (c) {
          var opt = el('option', { value: c }, c);
          if (c === p.defaultValue) { opt.selected = true; }
          input.appendChild(opt);
        });
      } else {
        input = el('input', { id: id, name: p.name, type: 'text', maxlength: '40', required: 'required' });
        input.value = p.defaultValue;
      }
      field.appendChild(input);
      box.appendChild(field);
    });
  }

  function renderSources(files) {
    var tabs = $('source-tabs');
    tabs.textContent = '';
    files.forEach(function (f, i) {
      var tab = el('button', { type: 'button', 'class': 'tab' + (i === 0 ? ' active' : ''), role: 'tab', title: f.path }, f.name);
      tab.addEventListener('click', function () {
        Array.prototype.forEach.call(tabs.children, function (t) { t.classList.remove('active'); });
        tab.classList.add('active');
        showCode(f.content);
      });
      tabs.appendChild(tab);
    });
    showCode(files.length ? files[0].content : '// no source');
  }

  function showCode(content) {
    var pre = $('source-code');
    pre.textContent = '';
    content.replace(/\s+$/, '').split('\n').forEach(function (line, i) {
      pre.appendChild(el('span', { 'class': 'ln', 'data-n': String(i + 1) }, line || ' '));
    });
  }

  function renderResult(result) {
    $('result').hidden = false;
    var outcome = $('result-outcome');
    outcome.textContent = result.outcome;
    outcome.classList.toggle('failed', !result.success);
    $('result-meta').textContent = result.steps.length + ' steps · ' + result.durationMillis + ' ms';
    var list = $('result-trace');
    list.textContent = '';
    result.steps.forEach(function (s) {
      var li = el('li');
      li.appendChild(el('span', { 'class': 'idx' }, String(s.index)));
      li.appendChild(el('span', { 'class': 'kind kind-' + s.kind }, s.kind));
      li.appendChild(el('span', { 'class': 'msg' }, s.message));
      list.appendChild(li);
    });
  }

  function showError(err) {
    var box = $('run-error');
    box.hidden = false;
    box.textContent = err.message + (err.details && err.details.length ? ' — ' + err.details.join('; ') : '');
  }

  function load(id, push) {
    current = id;
    $('run-error').hidden = true;
    $('result').hidden = true;
    document.querySelectorAll('.sidebar a').forEach(function (a) {
      a.classList.toggle('active', a.getAttribute('data-id') === id);
    });
    if (push) { history.pushState({ id: id }, '', '?exercise=' + encodeURIComponent(id)); }

    getJson(api + '/exercises/' + encodeURIComponent(id)).then(function (ex) {
      $('ex-number').textContent = 'Exercise ' + ex.number;
      $('ex-style').textContent = ex.configStyle;
      $('ex-title').textContent = ex.title;
      $('ex-module').textContent = ex.moduleLabel;
      $('ex-concept').textContent = ex.concept;
      var take = $('ex-takeaway');
      take.textContent = '';
      take.appendChild(el('b', {}, 'Takeaway — '));
      take.appendChild(document.createTextNode(ex.takeaway));
      document.title = ex.number + ' ' + ex.title + ' — Spring Core Lab';
      renderParams(ex.parameters);
      run();
    }).catch(showError);

    getJson(api + '/exercises/' + encodeURIComponent(id) + '/sources').then(renderSources).catch(function () {
      showCode('// sources unavailable');
    });
  }

  function run() {
    var params = {};
    document.querySelectorAll('#ex-params [name]').forEach(function (input) {
      params[input.name] = input.value.trim();
      input.removeAttribute('aria-invalid');
    });
    $('run-error').hidden = true;
    var btn = $('run-btn');
    btn.disabled = true;
    getJson(api + '/exercises/' + encodeURIComponent(current) + '/run', {
      method: 'POST',
      headers: { 'Content-Type': 'application/json', 'Accept': 'application/json' },
      body: JSON.stringify({ params: params })
    }).then(renderResult).catch(function (err) {
      (err.details || []).forEach(function (d) {
        var name = d.split(' ')[0];
        var input = document.querySelector('#ex-params [name="' + name + '"]');
        if (input) { input.setAttribute('aria-invalid', 'true'); }
      });
      showError(err);
    }).then(function () { btn.disabled = false; });
  }

  $('run-form').addEventListener('submit', function (e) { e.preventDefault(); run(); });

  document.querySelectorAll('.sidebar a').forEach(function (a) {
    a.addEventListener('click', function (e) {
      e.preventDefault();
      load(a.getAttribute('data-id'), true);
      window.scrollTo({ top: 0, behavior: 'smooth' });
    });
  });

  window.addEventListener('popstate', function (e) {
    var id = (e.state && e.state.id) || root.getAttribute('data-selected');
    load(id, false);
  });

  load(root.getAttribute('data-selected'), false);
})();
