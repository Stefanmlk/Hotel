# Hotel - rezervacija soba

Konzolna aplikacija u Javi za upravljanje hotelom: sobe različitih vrsta, gosti i
rezervacije sa proverom zauzetosti i automatskim obračunom cene.

## Šta aplikacija radi
- dodavanje soba (jednokrevetna, dvokrevetna, apartman) i gostiju
- pregled svih soba i slobodnih soba za izabrani period (sa ukupnom cenom)
- pravljenje rezervacije (provera kapaciteta, datuma i preklapanja termina)
- otkazivanje rezervacije i pregled svih rezervacija

## Cene (polimorfizam)
- jednokrevetna: 5% popusta za 5 i više noći
- dvokrevetna: cena × broj noći (doručak uključen)
- apartman: 10% popusta za 7 i više noći + 30 EUR za čišćenje

## Struktura (OOP)
- `Soba` (apstraktna) -> `JednokrevetnaSoba`, `DvokrevetnaSoba`, `Apartman`
- `Rezervabilno` (interfejs)
- `Gost`, `Rezervacija`, `Hotel` (kolekcije `ArrayList`)
- `Main` (meni)

## Kako se pokreće
**Eclipse:** File -> New -> Java Project, kopirajte folder `src/hotel` u `src` projekta,
zatim desni klik na `Main.java` -> Run As -> Java Application.

**Komandna linija:**
```
javac -d bin src/hotel/*.java
java -cp bin hotel.Main
```
(Folder `bin/` se ne komituje.)

Datumi se unose u formatu `GGGG-MM-DD`, npr. `2027-07-15`.
