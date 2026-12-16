# Scenario Quality Checker (SQC)

## Opis projektu
**Scenario Quality Checker (SQC)** to narzędzie wspierające analityków oraz twórców narzędzi analitycznych w analizie, walidacji i formatowaniu wymagań funkcjonalnych zapisanych w postaci ustrukturyzowanych scenariuszy.

Aplikacja umożliwia:
* uzyskiwanie informacji ilościowych o scenariuszach (np. łączna liczba kroków wraz z pod-scenariuszami, liczba kroków ze słowami kluczowymi),
* wykrywanie potencjalnych błędów w zapisie scenariuszy (np. kroki nierozpoczynające się od aktora wykonującego czynność),
* transformację i formatowanie scenariuszy do różnych widoków (np. tekst z hierarchiczną numeracją kroków do dokumentacji lub uproszczony scenariusz ograniczony do określonego poziomu zagnieżdżenia).

Docelowo aplikacja udostępnia swoje funkcje zdalnie poprzez **REST API** (wymiana danych w formacie JSON) oraz w przyszłości poprzez **interfejs użytkownika (GUI)**.

---

## Notacja scenariuszy
Scenariusz składa się z:
1. **Nagłówka** określającego:
   * tytuł scenariusza,
   * aktorów zewnętrznych,
   * aktora systemowego.
2. **Listy kroków**, gdzie każdy krok może zawierać:
   * opcjonalne słowo kluczowe (np. `IF`, `ELSE`, `FOR EACH`),
   * nazwę aktora (zewnętrznego lub systemowego) oraz opis wykonywanej czynności,
   * zagnieżdżony **pod-scenariusz** (kolejne wcięte kroki podrzędne).

### Przykład scenariusza
* **Tytuł:** Dodanie książki
* **Aktorzy:** Bibliotekarz
* **Aktor systemowy:** System

```text
Bibliotekarz wybiera opcje dodania nowej pozycji książkowej
Wyświetla się formularz.
Bibliotekarz podaje dane książki.
IF: Bibliotekarz pragnie dodać egzemplarze książki
    Bibliotekarz wybiera opcję definiowania egzemplarzy
    System prezentuje zdefiniowane egzemplarze
    FOR EACH egzemplarz:
        Bibliotekarz wybiera opcję dodania egzemplarza
        System prosi o podanie danych egzemplarza
        Bibliotekarz podaje dane egzemplarza i zatwierdza.
        System informuje o poprawnym dodaniu egzemplarza i prezentuje zaktualizowaną listę egzemplarzy.
Bibliotekarz zatwierdza dodanie książki.
System informuje o poprawnym dodaniu książki.
```

---

## Architektura i technologie
* **Język:** Java
* **Narzędzie budowania:** Maven (`pom.xml`)
* **Komunikacja:** REST API (JSON)
* **Wzorzec projektowy:** Wizytator (Visitor) do analizy scenariuszy i pod-scenariuszy
* **Logowanie:** SLF4J (`DEBUG`, `INFO`)
* **Dokumentacja kodu:** Javadoc
* **CI/CD:** GitHub Actions

---

## Przydatne linki
* **Zasady punktowania sprintów i Definition of Done (DoD):** *https://docs.google.com/spreadsheets/d/e/2PACX-1vTn6j3M8pmGEzrsQk8mXse7lVHUdhYWkfxbkQiYI23rBtwM4N3bWw0qtupW-gesfCkcYasnZ-eEXl-F/pubhtml*
* **Tablica / Issues (Product Backlog i Sprint Backlog\Github issues):** *https://docs.google.com/spreadsheets/d/1BweH5pD-4dlNinWctB9nEgDQ_WgQvzzC/edit?gid=2145818532#gid=2145818532 \ https://github.com/sm1go/scenario_quality_checker/issues*

---

## Zespół i role
* **Product Owner:** *dr inż. Wojciech Complak*
* **Scrum Master:** *Kacper Noweta*
* **Proxy Product Owner:** *Anna Semrau*
* **Zespół deweloperski:** *Patryk Sioch, Maks Kuśnierz*

---

## Diagram UML

![Diagram klas UML](docs/uml/sqc-class-diagram.png)
