# Essential Office Suite for desktop

Aplicación de escritorio en Rust con Slint, compatible con Linux y Windows.

## Compilar

```bash
cd desktop
cargo build --release
```

## Ejecutar

```bash
cd desktop
cargo run
```

## CI

El workflow `.github/workflows/build.yml` compila el APK de Android y los binarios de escritorio para Linux y Windows.
