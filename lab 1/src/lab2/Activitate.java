package lab2;

import java.util.HashSet;
import java.util.Set;

public class Activitate {
    private String nume;
    private Profesor profesor;
    private Set<Elev> participanti;

    public Activitate(String nume, Profesor profesor) {
        this.nume = nume;
        this.profesor = profesor;
        this.participanti = new HashSet<>();
    }

    public String getNume() {
        return nume;
    }

    public Profesor getProfesor() {
        return profesor;
    }

    public Set<Elev> getParticipanti() {
        return participanti;
    }

    public boolean adaugaElev(Elev e) {
        participanti.add(e);
        e.adaugaActivitate(nume); // actualizează și lista elevului
        return false;
    }

    public boolean eliminaElev(Elev e) {
        participanti.remove(e);
        e.eliminaActivitate(nume); // actualizează și lista elevului
        return false;
    }

    public int getNumarParticipanti() {
        return participanti.size();
    }

    @Override
    public String toString() {
        return "Activitate{" +
                "nume='" + nume + '\'' +
                ", profesor=" + profesor +
                ", participanti=" + participanti.size() +
                '}';
    }
}
