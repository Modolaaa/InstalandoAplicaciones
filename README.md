# Instalando Aplicaciones - OIA 2016

Este repositorio contiene dos soluciones al problema **"Instalando aplicaciones"** del Certamen Nacional OIA 2016 (Nivel 1, Problema 3).  
El objetivo es determinar la **mínima cantidad de aplicaciones consecutivas** que deben eliminarse del celular para liberar al menos la cantidad de MB necesarios (`A`) para instalar una nueva aplicación.

---

## 🧩 Descripción del problema

María tiene un teléfono lleno de aplicaciones. Se sabe cuántos MB ocupa cada una y cuántos MB consecutivos necesita liberar para instalar una nueva aplicación.

**Entrada:**
- `C`: número de aplicaciones instaladas (1 ≤ C ≤ 50.000)
- `A`: cantidad de MB que requiere la nueva aplicación
- Una lista con los tamaños de cada aplicación en MB, en el orden en que están almacenadas.

**Salida:**
- La cantidad mínima de aplicaciones consecutivas que deben borrarse para liberar al menos `A` MB.

**Ejemplo:**
```
Entrada:
10 100
42 2 50 10 1 50 30 24 18 23

Salida:
3
```
(Eliminando las apps de 50, 30 y 24 MB).

---

## 💡 Solución 1: Enfoque de Fuerza Bruta (Lautaro)

### Código

```java
class Main {
    public static void main(String[] args) {
        System.out.println(instalandoAplicaciones(10,100, new int[]{42,2,50,10,1,50,30,24,18,23}));
    }
    
    public static int instalandoAplicaciones(int cantApps, int tamApp, int [] apps){
        int max = cantApps;
        boolean solEncontrada = false;
        
        for(int i = 0; i<apps.length;i++){
            int contador = 0;
            int sum = 0;
            int j = i;
            
            while(j<apps.length && sum<tamApp && contador<max){
                sum += apps[j];
                contador++;
                j++;
            }
            if(sum>=tamApp){
                max=contador;
                solEncontrada = true;
            }
        }
        return solEncontrada? max : -1;
    }
}
```

### Explicación

Este método recorre **todas las posiciones posibles** de inicio `i` y, desde cada una, acumula los valores hasta alcanzar o superar el tamaño `tamApp`.  
Guarda la cantidad mínima de aplicaciones consecutivas necesarias.

**Ventajas:**
- Fácil de entender e implementar.
- Devuelve el resultado correcto.

**Desventajas:**
- Complejidad **O(n²)**.
- Para `C = 50.000`, puede realizar millones de operaciones, siendo ineficiente para los límites del problema.

---

## 🚀 Solución 2: Enfoque con Ventana Deslizante (Optimizada)

### Código

```java
public static int instalandoAplicaciones(int cantApps, int tamApp, int[] apps) {
    int izquierda = 0, suma = 0;
    int minApps = Integer.MAX_VALUE;

    for (int derecha = 0; derecha < cantApps; derecha++) {
        suma += apps[derecha];  // Expandimos la ventana

        // Intentamos reducir la ventana desde la izquierda si ya alcanzamos el objetivo
        while (suma >= tamApp) {
            minApps = Math.min(minApps, derecha - izquierda + 1);
            suma -= apps[izquierda];
            izquierda++;
        }
    }
    return minApps == Integer.MAX_VALUE ? -1 : minApps;
}
```

### Explicación paso a paso

Este algoritmo utiliza una **ventana deslizante** definida por dos índices (`izquierda` y `derecha`) que delimitan un bloque de aplicaciones consecutivas.

1. **Expandir la ventana:** Se suma `apps[derecha]` hasta alcanzar o superar el espacio requerido.
2. **Reducir la ventana:** Si ya se cumple la condición, se intenta mover `izquierda` hacia la derecha para encontrar una subsecuencia más corta que también cumpla la suma mínima.
3. **Repetir:** Se avanza `derecha` y se ajusta la ventana continuamente.

### Complejidad
- Tiempo: **O(n)** (cada elemento se agrega y se quita una sola vez).
- Memoria: **O(1)**.

### Ventajas
- Mucho más eficiente.
- Escalable hasta el límite máximo del problema.
- Produce el mismo resultado que el método de fuerza bruta.

---

## 📊 Comparación de enfoques

| Característica | Fuerza bruta | Ventana deslizante |
|----------------|---------------|--------------------|
| Complejidad | O(n²) | O(n) |
| Legibilidad | Alta | Alta |
| Eficiencia | Baja | Excelente |
| Escalabilidad | Mala | Muy buena |
| Resultado | Correcto | Correcto |

---

## 🧠 Conclusión

La solución de fuerza bruta es útil para **entender la lógica del problema**, pero la técnica de **ventana deslizante** es la forma más eficiente y elegante de resolverlo.

---

**Autor del README:** Equipo Epsilon
