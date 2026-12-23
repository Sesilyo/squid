# Squid (SQD) CLI Designs

## Atoms

- **Input indicator**: `30> `
  - `30> <command here>`

- **Breadcrumb** (replaces the old main header and menu title)
  ```text
  sqd > Logging > Write
  30> 
  ```
  - delimiter: ` > `
  - printed on the line above the input indicator
  - shown only inside a flow; hidden at the root (`sqd` only)

- **Session controls** (colon prefix, handled before parsing)
  - `:b` back one step (no-op at the root)
  - `:q` quit Squid

- **Squid commands** (`--` prefix)
  - `--commands` list all commands
  - `--commands curr-flow` list the inputs valid at the current step of a flow

## Samples

### At the root
```text
30> --version
Squid version alpha
30> --inti
Unknown command: --inti
30> --init
'--init' expects 1 argument, got 0.
```

### Going back
```text
30> --init log
sqd > Logging
30> :b
30> 
```