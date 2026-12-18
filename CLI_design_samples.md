# Squid (SQD) CLI Designs

## Atoms

- **Input indicator**: `30> `
  - `30> <command here>`
  
- **Main Header** (current stage in flow):
  ```text
  === <current stage> ===
  ```

- **Menu title** (current stage in flow):
  ```text
  +--- <menu title> ---+
  ```
  
- **Breadcrumb**
  ```text
  Menu +- View +- All --
  ```
  
  ```text
  Menu +- View --
  ```
  
  - in-between crumbs: `+-`
  - after latest crumb: `--`
  
  
- **Options**
  - only up to 4 options at a time (option index 0 not included, 0 always reserved as exit)
  - fourth option is always a `[4] ...`
  ```text
  
  ```
  
## Samples