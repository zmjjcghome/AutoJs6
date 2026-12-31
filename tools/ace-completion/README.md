# Idlefish6 ACE Completion Tools

This directory owns the generated ACE completion artifacts for Idlefish6.

## Files

- `idlefish6_indices.source.json`: authoritative Idlefish6 completion source.
- `idlefish6_indices.schema.json`: JSON schema for the source shape.
- `idlefish6-api-model.mjs`: declaration-backed intermediate API model builder.
- `type-backed-api-model.mjs`: resolves namespace merges, nested members and aliases with the editor's TypeScript runtime.
- `generate-editor-assets.mjs`: refreshes both static indices and semantic declaration bundles, then verifies both paths.
- `import-idlefish6-dts.mjs`: imports selected Idlefish6 declaration files from a local declarations checkout. The checkout's `declarations/idlefish6/index.d.ts` is kept as it is (its order and the `aj6-main-app.d.ts` reference, which the editor's LSP generation reads for the core group); selected core files it does not reference yet are appended.
- `generate-idlefish6-indices-from-dts.mjs`: regenerates the completion source from bundled declaration files.
- `generate-idlefish6-indices.mjs`: generates `idlefish6_indices.js` and a build report.
- `generate-dts.mjs`: generates `lib.idlefish6.d.ts` from the same source.
- `verify-idlefish6-api-model.mjs`: verifies declaration-backed API model coverage.
- `verify-idlefish6-pro-only.mjs`: detects reserved Pro-only API names in source and runtime indices.
- `verify-idlefish6-indices.mjs`: verifies source structure and generated JS freshness.
- `verify-idlefish6-dts.mjs`: verifies generated `lib.idlefish6.d.ts` freshness and typed signatures.
- `test-completer.mjs`: runs the real browser completer in a Node VM.

## Commands

For the extracted Ace Editor plugin, first set the asset checkout in PowerShell:

```powershell
$env:IDLEFISH6_ACE_EDITOR_ROOT = 'D:\idea-projects\Idlefish6-Plugin-Ace-Editor'
```

This redirects asset imports, generated bundles and completion checks to the
plugin. Source indices and reports remain in this host repository. When the
variable is omitted, the sibling `Idlefish6-Plugin-Ace-Editor` checkout is used.
The distribution directory is read from that checkout's `tools/ace-lsp/ace-builds-lock.json`.

After publishing and synchronizing declarations, use the unified entry point:

```text
node tools/ace-completion/generate-editor-assets.mjs
node tools/ace-completion/generate-editor-assets.mjs --check
```

The following individual commands are useful for focused work:

```text
node tools/ace-completion/import-idlefish6-dts.mjs "<path-to-Idlefish6-TypeScript-Declarations>"
node tools/ace-completion/generate-idlefish6-indices-from-dts.mjs
node tools/ace-completion/generate-idlefish6-indices.mjs
node tools/ace-completion/generate-dts.mjs
node tools/ace-completion/verify-idlefish6-api-model.mjs
node tools/ace-completion/verify-idlefish6-pro-only.mjs
node tools/ace-completion/verify-idlefish6-indices.mjs
node tools/ace-completion/verify-idlefish6-dts.mjs
node tools/ace-completion/test-completer.mjs
```

Generated outputs:

- `<locked Ace asset root>/idlefish6/idlefish6_indices.js`
- `<locked Ace asset root>/idlefish6/types/lib.idlefish6.d.ts`
- `<locked Ace asset root>/idlefish6/types/idlefish6`
- `build/reports/ace-completion/idlefish6-api-model.json`
- `build/reports/ace-completion/idlefish6-api-model-report.md`
- `build/reports/ace-completion/idlefish6-indices-report.md`

`idlefish_indices.js` remains a compatibility fallback only. New broad Idlefish6 entries should come from the bundled selected `aj6-int-*.d.ts` files first, then from explicit source JSON fallback entries when the declaration parser cannot infer them safely.

JSOX Array, Number and Math extensions are generated separately and become available only
after an explicit unshadowed top-level `jsox` / `$jsox` activation in the current script.
Nested module paths and `$` aliases share the same declarations as their canonical objects.
