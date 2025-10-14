package lab2;

public class Main {
    public static void main(String[] args) {
        Scoala scoala = new Scoala();

        // cream clase
        Clasa c1A = new Clasa(30, NumarClasa.I, 'A');
        Clasa c1B = new Clasa(25, NumarClasa.I, 'B');
        Clasa c2A = new Clasa(28, NumarClasa.II, 'A');

        // adaugam clase in scoala
        scoala.adaugaClasa("1A", c1A);
        scoala.adaugaClasa("1B", c1B);
        scoala.adaugaClasa("2A", c2A);

        // adaugam elevi
        Elev ana = new Elev("Ana", Gen.Feminin);
        Elev madalin = new Elev("Madalin", Gen.Masculin);
        Elev stefania = new Elev("Stefania", Gen.Feminin);
        Elev cristi = new Elev("Cristi", Gen.Masculin);
        Elev cristina = new Elev("Cristina", Gen.Feminin);

        scoala.adaugaElevInClasa("1A", ana);
        scoala.adaugaElevInClasa("1A", madalin );
        scoala.adaugaElevInClasa("1B", stefania);
        scoala.adaugaElevInClasa("2A", cristi);
        scoala.adaugaElevInClasa("2A", ana);


        scoala.afiseazaStructura();


        System.out.println("\nStergem elevul 'Ana' (toate aparitiile):");
        scoala.eliminaElevDupaNume("Ana");
        scoala.afiseazaStructura();

        // stergem o clasa
        System.out.println("\nStergem clasa 1B:");
        scoala.eliminaClasa("1B");
        scoala.afiseazaStructura();

        // adaugam activitati
        scoala.adaugaActivitate("Fotbal", new Activitate("Fotbal", new Profesor("Alex")));
        scoala.adaugaActivitate("Cor", new Activitate("Cor", new Profesor("Sebi")));
        scoala.adaugaActivitate("Pictura", new Activitate("Pictura", new Profesor("Madalin")));

        // inscriem elevi la activitati (chiar daca nu sunt in clase)
        Elev Ana = new Elev("Ana", Gen.Feminin);
        Elev Madalin = new Elev("Madalin", Gen.Masculin);

        scoala.inscrieElevLaActivitate("Fotbal", Ana);
        scoala.inscrieElevLaActivitate("Cor", Ana);
        scoala.inscrieElevLaActivitate("Pictura", Madalin);

        // afisam top activitati
        System.out.println("\nTop activitati extracurriculare:");
        scoala.afiseazaTopActivitati();

        // afisam numarul elevilor inscrisi la cel putin o activitate
        scoala.afiseazaNumarEleviCuActivitati();
    }
}