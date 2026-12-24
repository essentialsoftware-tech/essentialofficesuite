# Essential Office Suite for desktop

Aplicación de escritorio nativa en Rust con GTK4 y libadwaita.

## Dependencias del sistema

Debian o Ubuntu:

```bash
sudo apt install pkg-config libgtk-4-dev libadwaita-1-dev
```

Fedora:

```bash
sudo dnf install pkgconf-pkg-config gtk4-devel libadwaita-devel
```

## Compilar y ejecutar

```bash
cd desktop
cargo run
```

## Estado

Incluye una ventana libadwaita con selector de vistas para Inicio, Documentos y Conector MCP. La conexión real del Conector MCP requiere el servicio backend.
