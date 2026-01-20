Viikkotehtävä 2, paranneltu versio viikkotehtävä 1. Tässä versiossa voi lisätä listaan tehtäviä ja antaa niille nimen ja takarajan (pvm). Tehtävät voi myös poistaa, järjestellä uudelleen pvm mukaan, merkata tehdyiksi ja filteröidä sen mukaan, onko ne tehty vai ei.

Composessa tilanhallinta toimii siten, että se määrittelee miltä käyttöliittymä näyttää. Käyttöliittymä päivittyy automaattisesti, kun jonkin muuttujan arvo muuttuu. 
Tosin, mikä tahansa muuttuja ei laukaise tätä vaan sen täytyy olla jokin, mitä compose seuraa, esim. mutablestateof()).
Viewmodel on parempi kuin remember, sillä se säilyttää tilansta konfiguraatiomuutosten yli, esim. jos käyttäjä kääntää ruudun vaakatasoon.
