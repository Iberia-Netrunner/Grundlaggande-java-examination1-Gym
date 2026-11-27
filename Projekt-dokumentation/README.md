# Project Gym Plan

## Vad gör programmet?
Programmet hanterar olika medlemskap, visar vad som ingår i dem och kontrollerar att antal pass inte kan bli negativt. Varje medlemskap har sin egna medlem med namn.
De kommer finnas 3 medlemskapstyper bas premium och senare student.
Superklassen kommer ha en räknare som håller koll på antalet medlemmar med static.
Träna kommmer vara en metod som körs med for-loop.

## Hur kommer programmet fungera?
Main skapar olika medlemskap (Bas,Premium och Student) som objekt.
sedan skickas dom till en gemensam metod som tar emot superklassen Mdelemskap. Metoden anropar den abstrakta metoden utan att kolla vilken typ objektet är. Java väljer automatiskt subklassen egen version (override)
Fälten i Medlemskap är private och ska ha getters så att andra klasser kan läsa samt anropa med getters. Antalet kommer ökas när en ny objekt skapas i main.
For loopen kommer se till att varje gång en person tränar så kommer det dras av på antalPass.

## Gemensamt och skillnader
### Gemensamt
**Fält**
Alla medlemskap har ett namn (`namn`), och ett antal antal träningspass (`antalPass`)
**Konstruktor** 
Alla subklasser använder superklassen konstruktor via `super()`, vilket samtidigt ökar `static` räknaren
**Metoder**
Alla medlemskap använder samma getters och samma regel i `setAntalPass()` som stoppar negativa värden.
Alla subklasser är tvingade att använda/implementera den abstrakta metoden `visa` 

### Skillnader
Alla tre klasser har sin egna version av visa som skriver ut de unika medlemskapet.
Detta med hjälp av Override.

## Klassstruktur

**Superklass**
Superklass kommer vara Medlemskap, en abstract klass som kommer 
att fungera som en mall för vad subklasserna ska innehålla.

**Subklass**
Projektet kommer innehålla 2-3 subklasser som kommer ärva konstruktor och metoder från superklassen.
Bas, premium och student.


## .gitignore
.idea/ *.iml 
out/
Dessa filer ska inte med. Out kommer skapas när du kör programmet för första gången.
Har med den i out redan nu, filerna som kommer ligga i den mappen är kompilerade filer.
När man kör koden så kompileras koden av Javac i JDK från källkod till bytecode (det är här .class filerna skapas).
Sedan översätter JVM (Java virtual Machine) .class filerna från nytecode till maskinkod.
















