# Powergym

## 1. Hur man kör programmet

Öppna projektet i Intellij och kör `main` i `Main.java` det är där programmet körs med den gröna knappen. Då kommer utskriften i terminalen bli:

```text
===Welcome to PowerGym===
Antal medlemmar på Gymmet: 3
Medlem: Markus Javasson Antal pass: 5 Förmån: Gruppträning
Medlem: Gym Pythonsson Antal pass: 10 Förmån: Gruppträning & Spa
Medlem: Göran Helmenryd Antal pass: 15 Förmån: Gruppträning & Spa
Markus Javasson tränar Har 4 pass kvar
Markus Javasson tränar Har 3 pass kvar
Markus Javasson tränar Har 2 pass kvar
Markus Javasson tränar Har 1 pass kvar
Markus Javasson tränar Har 0 pass kvar
0 pass kvar, skaffa ett liv
Gym Pythonsson tränar Har 9 pass kvar
Ogiltigt värde: Kan inte sätta antal pass till 0 eller mindre. Antal pass är: 15
Göran Helmenryd tränar Har 14 pass kvar
===Medlemskaps priser===
Pris Bas: 199.0 kr
Pris Premium: 299.95 kr
Pris Student: 224.25 kr
```

## 2. Felsökning 

Jag hade problem med att välja vilken metod som jag skulle kunna skapa för att få fram och visa priset för både Bas och Premium.
En miss jag gjorde var att getter måste ha en retursats för att skicka tillbaka värde, jag skrev istället en println vilket gav mig felmeddelande i IntelliJ “Missing return statement”. Så jag korrigerade detta med att istället skriva ett värde med return och sedan använda ett utskrift I main som anropar gettern. 
Jag kunde ha gjort en void-metod som bara skriver ut priset direkt I konsolen men då blir aldrig priset återanvändbart värde.
Nackdelen är att koden I Main inte blir lika clean, eftersom jag måste skriva hela utskriften där istället för bara anropa en metod som sköter utskriften själv.

**Felaktig kod i bas.java:**
```java
public double getPris() {
        System.out.println("Pris för bas: “ + b1.getPris() + “ kr");
    }

```
**Efter korrigering:**
```java
public double getPris() {
    return 199;
}

```

```text
Output:
Pris för Bas: 199.0 kr
```

**Teoretisk förståelse**
Hade lite problem med att förstå varför man ska använda abstract class jämfört med vanlig class, studerade mer och skrev ned i projekt dokumentation. 

**Kodkorrigering**
Missade att sätta override på några utav metoderna vilket jag åtgärdade i commit: 2a739dd.
Har även haft små syntaxfel ex. glömt att ha () i slutet av en metod men inga större problem.

## 3. Hjälpmedel 

Använt mig av AI, studieguiden och Brocode på youtube för att förstå abstract class, static och polymorfism från annan perspektiv. 
Har även visat min kod samt övat muntligt med klasskamrat. Metoden som jag har använt vid hjälp av AI är att AI ska ge mig en helhetsbild av projektet och när det har kommit till själva programmeringsdelen så har jag bett AI att först beskriva vad jag ska göra för att jag själv ska försöka först och ifall jag fastnade någonstans så bad jag om mer tydlig hjälp.

## 4. Ny sort

Jag skapade klassen `Student.java` och i Main skrev jag två rader: 
`Main: Medlemskap s1 = new Student("Göran Helmenryd", 15);` 
och `skrivUt(s1);`. skrivUt behöver inte ändras utan den tar typen `Medlemskap` och `Student` är ett Medlemskap så den kör studentens metod`visa()`. 
Detta funkar tack vare polymorf, när vi har abstract metod så garanterar vi att abstrakta metoderna som den abstraka superklassen har även finns i subklasserna, det fungerar som en kedja: abstract superklass -> abstract metod visa() -> subklass -> @override av visa().
