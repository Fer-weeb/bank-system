# 🏦 Bank System — Java + POO

Sistema de banco en consola que demuestra Programación Orientada a Objetos en Java.

## Funcionalidades
- Crear cuentas con número generado automáticamente
- Ver todas las cuentas registradas
- Depositar dinero en una cuenta
- Retirar dinero con validación de fondos
- Consultar saldo

## Estructura
```
bank-system/
├── Main.java     → Menú principal y flujo de la app
├── Banco.java    → Gestión de cuentas (ArrayList, búsqueda)
└── Cuenta.java   → Clase cuenta con encapsulamiento y métodos
```

## Conceptos POO aplicados
| Concepto         | Dónde se aplica                        |
|------------------|----------------------------------------|
| Encapsulamiento  | Atributos `private` + getters en Cuenta |
| Abstracción      | Métodos `depositar()`, `retirar()`     |
| Responsabilidad  | Cada clase tiene su propia lógica      |
| Colecciones      | `ArrayList<Cuenta>` en Banco           |

## Cómo ejecutar

### Opción 1 — Terminal
```bash
javac *.java
java Main
```

### Opción 2 — VSCode
1. Instala la extensión **Extension Pack for Java**
2. Abre la carpeta `bank-system` en VSCode
3. Abre `Main.java` y presiona **Run** (▶️)

## Ejemplo de uso
```
╔══════════════════════════╗
║     🏦  BANCO JAVA       ║
╠══════════════════════════╣
║ 1. Crear cuenta          ║
║ 2. Ver cuentas           ║
║ 3. Depositar             ║
║ 4. Retirar               ║
║ 5. Ver saldo             ║
║ 6. Salir                 ║
╚══════════════════════════╝

Opción: 1
Nombre del titular: Ana García
Saldo inicial: $500
✅ Cuenta creada: CTA-1001

Opción: 3
Número de cuenta: CTA-1001
Monto a depositar: $200
✅ Depósito exitoso. Nuevo saldo: $700.00
```
