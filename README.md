
# Contractes de Palma

Eina de transparència i codi obert per unificar, netejar i fer consultables els contractes menors adjudicats per l'Ajuntament de Palma.

Inspirat en la filosofia del lluitador Jaime Obregón, de projectes de tecnologia cívica com `contratosdecantabria.es`: **«Publicat no és el mateix que públic»**.
https://github.com/JaimeObregon

## El problema
L'Ajuntament de Palma publica els contractes menors en fitxers trimestrals separats (Excel i PDF). Això impedeix respondre preguntes bàsiques sense fer feina manual repetitiva:
- Quines empreses acumulen més contractes menors al llarg dels anys?
- Quant es gasta per àrea o concepte?
- Hi ha possibles fraccionaments de contractes propers al límit legal (15.000 € en serveis/subministraments o 40.000 € en obres)?

## Font de dades oficial
- **Portal:** Perfil del Contractant de l'Ajuntament de Palma
- **Publicacions trimestrals:** https://perfilcontractant.palma.es/-/es-publiquen-peri%C3%B2dicament-els-contractes-menors-formalitzats-amb-informaci%C3%B3-detallada-dels-seus-imports-i-els-seus-adjudicataris/ca/

## Abast del projecte

### Versió 1 (Objectiu actual)
- [ ] Descarregar i inspeccionar els fitxers trimestrals oficials.
- [ ] Crear un programa en Java que llegeixi les dades, les netegi (espais, majúscules, formats d'imports i dates, noms d'empreses duplicats) i generi una sortida unificada.
- [ ] Dissenyar una base de dades relacional (MySQL) normalitzada i carregar-hi tots els registres.
- [ ] Escriure consultes SQL per respondre preguntes reals d'auditoria.
- [ ] Crear una web estàtica o lleugera (HTML/CSS/JS) per cercar i filtrar els contractes de forma ràpida.

### Futur (Fora de la v1 per no atabalar-nos)
- Actualització automàtica periòdica (descàrrega programada).
- Creuament amb dades d'empreses municipals (IME, EMT, PalmaActiva...) o del Govern Balear.
- Extracció de dades de PDFs complexos.

## Stack tècnic (Enfocament frugal)
- **Processament i neteja:** Java
- **Base de dades:** MySQL
- **Control de versions:** Git i GitHub
- **Web (fase final):** HTML, CSS i JavaScript lleuger

## Estructura del repositori
- `data/raw/` -> Fitxers originals descarregats sense tocar (font de veritat).
- `data/clean/` -> Fitxers unificats i nets generats pel nostre programa.
- `sql/` -> Esquema de taules (DDL) i consultes d'anàlisi.
- `src/` -> Codi font del processador de dades.
- `docs/` -> Notes d'anàlisi, diagrames de base de dades i incidències trobades a les dades oficials.

## Registre de dubtes i aprenentatge
*(Aquí aniré apuntant cada cosa nova que hagi d'aprendre per resoldre el següent pas)*
- [ ] Com exportar o llegir un fitxer Excel/CSV des de Java.
- [ ] Com dissenyar el model relacional per a contractes i adjudicataris.
- [ ] Com connectar Java amb MySQL (o importar CSV directament a MySQL).
- [ ] Aprendre a fer POO.

