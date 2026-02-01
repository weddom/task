# FileCabinet

Rekurencyjne wyszukiwanie w drzewie folderów zbudowanym na wzorcu Composite.

## API

| Metoda | Opis |
|---|---|
| `findFolderByName(name)` | Zwraca pierwszy folder o danej nazwie (DFS) |
| `findFoldersBySize(size)` | Zwraca wszystkie foldery o danym rozmiarze (`SMALL` / `MEDIUM` / `LARGE`) |
| `count()` | Zwraca liczbę wszystkich obiektów w strukturze |

Każda metoda działa przez jedną rekurencyjną `flatten()`, która spłaszcza drzewo w `Stream<Folder>`.
