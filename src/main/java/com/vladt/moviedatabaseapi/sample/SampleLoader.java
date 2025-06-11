package com.vladt.moviedatabaseapi.sample;

import java.time.LocalDate;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.vladt.moviedatabaseapi.models.Actor;
import com.vladt.moviedatabaseapi.models.Genre;
import com.vladt.moviedatabaseapi.models.Movie;
import com.vladt.moviedatabaseapi.repositories.ActorRepository;
import com.vladt.moviedatabaseapi.repositories.GenreRepository;
import com.vladt.moviedatabaseapi.repositories.MovieRepository;

import lombok.*;

@Component
// @AllArgsConstructor
public class SampleLoader implements CommandLineRunner {
    
    private final GenreRepository genreRepository;
    private final MovieRepository movieRepository;
    private final ActorRepository actorRepository;

    // Spring will automatically inject these repositories
    public SampleLoader(GenreRepository genreRepository, MovieRepository movieRepository, ActorRepository actorRepository) {
        this.genreRepository = genreRepository;
        this.movieRepository = movieRepository;
        this.actorRepository = actorRepository;
    }
    @Override
    public void run(String... args) throws Exception {
        // Check if data already exists to prevent duplicates on every restart 
        if (movieRepository.count() == 0 && genreRepository.count() == 0 && actorRepository.count() == 0) {
            System.out.println("No data found. Loading sample data...");

            // Create and Save Genres
            Genre action = new Genre("Action");
            Genre sciFi = new Genre("Science Fiction");
            Genre drama = new Genre("Drama");
            Genre comedy = new Genre("Comedy");
            Genre horror = new Genre("Horror");

            genreRepository.save(action);
            genreRepository.save(sciFi);
            genreRepository.save(drama);
            genreRepository.save(comedy);
            genreRepository.save(horror);
            System.out.println("Genres saved.");


            // Create and Save Actors
            Actor alPacino = new Actor("Al Pacino", LocalDate.of(1940, 4, 25));
            Actor arnie = new Actor("Arnold Schwarzenegger", LocalDate.of(1947, 7, 30));
            Actor billPaxton = new Actor("Bill Paxton", LocalDate.of(1955, 5, 17)); 
            Actor bruceCampbell = new Actor("Bruce Campbell", LocalDate.of(1958, 6, 22));
            Actor bruceWillis = new Actor("Bruce Willis", LocalDate.of(1955, 3, 19));
            Actor christopherLloyd = new Actor("Christopher Lloyd", LocalDate.of(1938, 10, 22));
            Actor christopherWalken = new Actor("Christopher Walken", LocalDate.of(1943, 3, 31));
            Actor dannyDeVito = new Actor("Danny Devito", LocalDate.of(1944, 11, 17));
            Actor donaldPleasence = new Actor("Donald Pleasence", LocalDate.of(1919, 10, 5));
            Actor ernestBorgnine = new Actor("Ernest Borgnine", LocalDate.of(1917, 1, 24));
            Actor jackNicholson = new Actor("Jack Nicholson", LocalDate.of(1937, 4, 22));
            Actor jamieLeeCurtis = new Actor("Jamie Lee Curtis", LocalDate.of(1959, 11, 22));
            Actor kurtRussell = new Actor("Kurt Russell", LocalDate.of(1951, 3, 17));
            Actor robertDeNiro = new Actor("Robert De Niro", LocalDate.of(1943, 8, 17));
            Actor robertZDar = new Actor("Robert Z'Dar", LocalDate.of(1950, 3, 30));
            Actor samuelLJackson = new Actor("Samuel L. Jackson", LocalDate.of(1948, 12, 21)); 
            Actor sly = new Actor("Sylvester Stallone", LocalDate.of(1946, 7, 6)); 
            Actor timCurry = new Actor("Tim Curry", LocalDate.of(1946, 4, 19)); 
            Actor tomArnold = new Actor("Tom Arnold", LocalDate.of(1959, 3, 6)); 

            actorRepository.save(alPacino);
            actorRepository.save(arnie);
            actorRepository.save(billPaxton);
            actorRepository.save(bruceCampbell);
            actorRepository.save(bruceWillis);
            actorRepository.save(christopherLloyd);
            actorRepository.save(christopherWalken);
            actorRepository.save(dannyDeVito);
            actorRepository.save(donaldPleasence);
            actorRepository.save(ernestBorgnine);
            actorRepository.save(jackNicholson);
            actorRepository.save(jamieLeeCurtis);
            actorRepository.save(kurtRussell);
            actorRepository.save(robertDeNiro);
            actorRepository.save(robertZDar);
            actorRepository.save(samuelLJackson);
            actorRepository.save(sly);
            actorRepository.save(timCurry);
            actorRepository.save(tomArnold);

            System.out.println("Actors saved.");

            
            // Movie 1: Expendables
            Movie expendables = new Movie("Expendables", 2010, 103);
            expendables.addGenre(action); 
            expendables.addActor(sly);
            expendables.addActor(bruceWillis);
            expendables.addActor(arnie);    
            movieRepository.save(expendables); 

            // Movie 2: Expendables 2
            Movie expendables2 = new Movie("Expendables 2", 2012, 103);
            expendables2.addGenre(action); 
            expendables2.addActor(sly);
            expendables2.addActor(bruceWillis);    
            expendables2.addActor(arnie); 
            movieRepository.save(expendables2); 

            // Movie 3: True Lies
            Movie trueLies = new Movie("True Lies", 1994, 141);
            trueLies.addGenre(action); 
            trueLies.addGenre(comedy); 
            trueLies.addActor(arnie);    
            trueLies.addActor(billPaxton); 
            trueLies.addActor(jamieLeeCurtis);   
            trueLies.addActor(tomArnold);
            movieRepository.save(trueLies); 

            // Movie 4: Tango & Cash
            Movie tangoCash = new Movie("Tango & Cash", 1989, 104);
            tangoCash.addGenre(action); 
            tangoCash.addGenre(comedy); 
            tangoCash.addActor(sly);    
            tangoCash.addActor(kurtRussell); 
            tangoCash.addActor(robertZDar);   
            movieRepository.save(tangoCash); 

            // Movie 5: Maniac Cop
            Movie maniacCop = new Movie("Maniac Cop", 1988, 85);
            maniacCop.addGenre(horror);  
            maniacCop.addActor(bruceCampbell); 
            maniacCop.addActor(robertZDar);   
            movieRepository.save(maniacCop); 

            // Movie 6: Maniac Cop 2
            Movie maniacCop2 = new Movie("Maniac Cop 2", 1990, 90);
            maniacCop2.addGenre(horror);  
            maniacCop2.addActor(bruceCampbell); 
            maniacCop2.addActor(robertZDar);   
            movieRepository.save(maniacCop2); 

            // Movie 7: Halloween(1978)
            Movie halloween78 = new Movie("Halloween(1978)", 1978, 91);
            halloween78.addGenre(horror);  
            halloween78.addActor(jamieLeeCurtis); 
            halloween78.addActor(donaldPleasence);   
            movieRepository.save(halloween78); 

            // Movie 8: Halloween II(1981)
            Movie halloweenII81 = new Movie("Halloween II", 1981, 92);
            halloweenII81.addGenre(horror);  
            halloweenII81.addActor(jamieLeeCurtis); 
            halloweenII81.addActor(donaldPleasence);   
            movieRepository.save(halloweenII81); 

            // Movie 9: Escape from New York
            Movie escapefromNY = new Movie("Escape from New York", 1981, 99);
            escapefromNY.addGenre(action);  
            escapefromNY.addGenre(sciFi); 
            escapefromNY.addActor(kurtRussell); 
            escapefromNY.addActor(donaldPleasence);
            escapefromNY.addActor(ernestBorgnine);
            escapefromNY.addActor(jamieLeeCurtis);    
            movieRepository.save(escapefromNY); 

            // Movie 10: Escape from LA
            Movie escapefromLA = new Movie("Escape from LA", 1996, 101);
            escapefromLA.addGenre(action);  
            escapefromLA.addGenre(sciFi); 
            escapefromLA.addActor(kurtRussell); 
            escapefromLA.addActor(bruceCampbell); 
            movieRepository.save(escapefromLA); 

            // Movie 11: Sky High
            Movie skyHigh = new Movie("Sky High", 2005, 100);
            skyHigh.addGenre(comedy);
            skyHigh.addGenre(action);  
            skyHigh.addGenre(sciFi); 
            skyHigh.addActor(kurtRussell); 
            skyHigh.addActor(bruceCampbell); 
            movieRepository.save(skyHigh); 

            // Movie 12: All Quiet on the Western Front(1979)
            Movie allQuietWestFront79 = new Movie("All Quiet on the Western Front(1979)", 1979, 123);
            allQuietWestFront79.addGenre(drama); 
            allQuietWestFront79.addActor(ernestBorgnine); 
            allQuietWestFront79.addActor(donaldPleasence); 
            movieRepository.save(allQuietWestFront79); 
            
            // Movie 13: Congo
            Movie congo = new Movie("Congo", 1995, 109);
            congo.addGenre(sciFi); 
            congo.addGenre(action); 
            congo.addActor(timCurry); 
            congo.addActor(bruceCampbell); 
            movieRepository.save(congo); 

            // Movie 14: McHale's Navy(1997)
            Movie mcHaleNavy97 = new Movie("McHale's Navy(1997)", 1997, 108);
            mcHaleNavy97.addGenre(comedy); 
            mcHaleNavy97.addGenre(action); 
            mcHaleNavy97.addActor(tomArnold); 
            mcHaleNavy97.addActor(timCurry); 
            mcHaleNavy97.addActor(bruceCampbell); 
            mcHaleNavy97.addActor(ernestBorgnine); 
            movieRepository.save(mcHaleNavy97); 

            // Movie 15: One Flew Over the Cuckoo's Nest
            Movie oneFlewCuckooNest = new Movie("One Flew Over the Cuckoo's Nest", 1975, 133);
            oneFlewCuckooNest.addGenre(drama); 
            oneFlewCuckooNest.addActor(jackNicholson); 
            oneFlewCuckooNest.addActor(dannyDeVito); 
            oneFlewCuckooNest.addActor(christopherLloyd); 
            movieRepository.save(oneFlewCuckooNest); 

            // Movie 16: Pulp Fiction
            Movie pulpFiction = new Movie("Pulp Fiction", 1994, 154);
            pulpFiction.addGenre(drama); 
            pulpFiction.addActor(samuelLJackson); 
            pulpFiction.addActor(bruceWillis); 
            pulpFiction.addActor(christopherWalken); 
            movieRepository.save(pulpFiction); 

            // Movie 17: Twins
            Movie twins = new Movie("Twins", 1988, 107);
            twins.addGenre(comedy); 
            twins.addActor(arnie); 
            twins.addActor(dannyDeVito); 
            movieRepository.save(twins); 

            // Movie 18: Terms of Endearment
            Movie termsOfEndearment = new Movie("Terms of Endearment", 1983, 132);
            termsOfEndearment.addGenre(comedy); 
            termsOfEndearment.addGenre(drama);
            termsOfEndearment.addActor(jackNicholson); 
            termsOfEndearment.addActor(dannyDeVito); 
            movieRepository.save(termsOfEndearment); 

            // Movie 19: Terminator
            Movie terminator = new Movie("Terminator", 1984, 107);
            terminator.addGenre(sciFi); 
            terminator.addGenre(action);
            terminator.addActor(arnie); 
            terminator.addActor(billPaxton); 
            movieRepository.save(terminator); 

            // Movie 20: Commando
            Movie commando = new Movie("Commando", 1985, 90);
            commando.addGenre(action);
            commando.addActor(arnie); 
            commando.addActor(billPaxton); 
            movieRepository.save(commando); 

            // Movie 21: Clue
            Movie clue = new Movie("Clue", 1985, 94);
            clue.addGenre(comedy);
            clue.addActor(timCurry); 
            clue.addActor(christopherLloyd); 
            movieRepository.save(clue); 

            // Movie 22: Deer Hunter
            Movie deerHunter = new Movie("Deer Hunter", 1978, 183);
            deerHunter.addGenre(drama);
            deerHunter.addActor(robertDeNiro); 
            deerHunter.addActor(christopherWalken); 
            movieRepository.save(deerHunter); 

            // Movie 23: Godfather Part II
            Movie godfatherPartII = new Movie("Godfather Part II", 1974, 202);
            godfatherPartII.addGenre(drama);
            godfatherPartII.addActor(alPacino);
            godfatherPartII.addActor(robertDeNiro);  
            movieRepository.save(godfatherPartII); 

            // Movie 24: Heat
            Movie heat = new Movie("Heat", 1995, 170);
            heat.addGenre(action);
            heat.addGenre(drama);
            heat.addActor(alPacino);
            heat.addActor(robertDeNiro); 
            movieRepository.save(heat); 

            // Movie 25: Unbreakable
            Movie unbreakable = new Movie("Unbreakable", 2000, 106);
            unbreakable.addGenre(drama);
            unbreakable.addGenre(sciFi); 
            unbreakable.addActor(bruceWillis); 
            unbreakable.addActor(samuelLJackson); 
            movieRepository.save(unbreakable); 

            System.out.println("Sample movie data populated successfully.");
        } else {
            System.out.println("Database already contains data. Skipping sample data population by SampleLoader.");
        }
    }
}

