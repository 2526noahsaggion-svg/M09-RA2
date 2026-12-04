# Activitat 06: Espera `wait`

## 1. Per què s'atura l'execució al cap d'un temps?

El programa s'acaba aturant perquè tots els fils es queden bloquejats alhora sense que ningú els pugui despertar. 

Com que tenim 10 assistents i només hi ha 5 places disponibles, arriba un moment en què les 5 places s'omplen i els fils que intenten reservar es van quedant aturats al `wait()`. Quan els assistents que ja tenien plaça també decideixen tornar a reservar (per atzar, ja que va al 50%), també queden bloquejats al `wait()`. Al final, els 10 fils estan adormits esperant que s'alliberi alguna plaça, però com que no queda cap fil actiu executant-se, ningú pot cridar al `notifyAll()` i el programa es queda parat per sempre.

---

## 2. Què passaria si canviem les probabilitats?

### Cas 1: 70% `(ferReserva)` - 30% `(cancel·lar)`

En posar molta més probabilitat de reservar que de cancel·lar, les 5 places s'omplen molt ràpid. Això fa que gairebé de seguida tots els fils intentin reservar alhora i es quedin bloquejats al `wait()`, aturant el programa en molt poques línies.

**Porció de codi modificada en `Assistent.java`:**
```java
if (random.nextDouble() < 0.7) {
    esdeveniment.ferReserva(this);
} else {
    esdeveniment.cancelaReserva(this);
}
````
**Sortida de codi**
```java
Assistent-8 ha fet una reserva. Places disponibles: 0
Assistent-5 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-5 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-1 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-1 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-0 ha cancel·lat una reserva. Places disponibles: 1
Assistent-9 ha fet una reserva. Places disponibles: 0
Assistent-5 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
```
### Cas 2: 30% `ferReserva` - 70% `cancelaReserva`

Si ho posem al revés, els assistents intenten cancel·lar molt més del que reserven. Surten moltíssims missatges dient que no es pot cancel·lar una reserva inexistent i costa molt que s'arribin a omplir les 5 places al mateix temps. Per això el programa triga moltíssim més a bloquejar-se o sembla que no s'aturi mai.

**Porció de codi modificada en `Assistent.java`:**
```java
if (random.nextDouble() < 0.3) {
    esdeveniment.ferReserva(this);
} else {
    esdeveniment.cancelaReserva(this);
}
````
**Sortida de codi**
```java
Assistent-0 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-8 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-9 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-1 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-1 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-1 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-3 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-0 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-3 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-3 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-3 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-3 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
Assistent-3 no ha pogut cancel·lar una reserva inexistent. Places disponibles: 0
```

## 3. Per què fa falta la llista i no valdria només amb una variable sencera?

Fa falta una llista per poder identificar exactament quin assistent té una reserva activa.
Amb només una variable sencera (int), qualsevol fil sense reserva podria cancel·lar i alliberar places d'altres companys.
Gràcies a la llista podem comprovar amb contains() si aquell assistent realment ha reservat abans.
D'aquesta manera evitem cancel·lacions falses i mantenim el control real sobre qui ocupa cada plaça.