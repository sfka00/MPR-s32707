import java.util.*;

public class Main {
    public static void main(String[] args) {
        System123 system2 = new System123();
        Pracownik p1 = new Pracownik("Adam","TechCorp","Karl",Stanowiska.STAŻYSTA,"AdamKarl123@gmail.com");
        Pracownik p2 = new Pracownik("Marcin","TechCorp","Borek",Stanowiska.PREZES,"MarcinBorek123@gmail.com");
        Pracownik p3 = new Pracownik("Marek","TechCorp","Kowalski",Stanowiska.PROGRAMISTA,"MarekKowalski123@gmail.com");
        Pracownik p4 = new Pracownik("Arek","TechCorp","Kawa",Stanowiska.WICEPREZES,"ArekKawa123@gmail.com");
        Pracownik p5 = new Pracownik("Jarek","TechCorp","Nowak",Stanowiska.MANAGER,"JarekNowak123@gmail.com");
        Pracownik p6 = new Pracownik("Pawel","TechCorp","Ciamajda",Stanowiska.PROGRAMISTA,"PawelCiamajda123@gmail.com");
        Pracownik p7 = new Pracownik("Anna","TechCorp","Kot",Stanowiska.PROGRAMISTA,"AnnaKot123@gmail.com");
//        Pracownik p8 = new Pracownik("ABC","ABC","ABC",Stanowiska.STAŻYSTA,"AnnaKot123@gmail.com");
        system2.dodajPracownika(p1);
        system2.dodajPracownika(p2);
        system2.dodajPracownika(p3);
        system2.dodajPracownika(p4);
        system2.dodajPracownika(p5);
        system2.dodajPracownika(p6);
        system2.dodajPracownika(p7);
//        system2.dodajPracownika(p8);


        System.out.println("Lista pracownikow: ");
        system2.pokazPracownikow();
        System.out.println("\n\n\n");


        System.out.println("Lista pracownikow po firmie: ");
        List<Pracownik> TCPracownicy = system2.szukajPoFirmie("TechCorp");
        for(Pracownik p : TCPracownicy){
            System.out.println(p);
        }
        System.out.println("\n\n\n");



        TCPracownicy.sort(new Comparator<Pracownik>() {
            public int compare(Pracownik p1, Pracownik p2) {
                return p1.getNazwisko().compareTo(p2.getNazwisko());
            }
        });
        System.out.println("Sort po nazwisku: ");
        for(Pracownik p : TCPracownicy){
            System.out.println(p);
        }


        System.out.println("\n\n\n");

        Map<Stanowiska, List<Pracownik>> grupa = system2.grupujPoStanowisku();
        for (Stanowiska s : grupa.keySet()) {
            System.out.println("Stanowisko: " + s.getNazwa());
            for (Pracownik p : grupa.get(s)) {
                System.out.println("  " + p);
            }
        }

        System.out.println("\n\n\n");

        Map<Stanowiska, Integer> liczbaNaStanowisku = system2.policzPracownikowNaStanowisku();
        System.out.println("Liczba pracownikow na każdym stanowisku: ");
        for (Stanowiska s : liczbaNaStanowisku.keySet()) {
            System.out.println(s.getNazwa() + ": " + liczbaNaStanowisku.get(s));
        }
        System.out.println("\n\n\n");
        System.out.println("Srednie wynagrodzenie w organizacji: " + system2.srednieWynagrodzenie());

        Pracownik najbogatszy = system2.pracownikZNajwyzszaPensja();
        System.out.println("Pracownik z najwyzszym wynagrodzeniem: ");
        System.out.println(najbogatszy);

    }
}
enum Stanowiska {
    STAŻYSTA("Stażysta",3000),
    PROGRAMISTA("Programista",8000),
    MANAGER("Manager",12000),
    WICEPREZES("Wiceprezes",18000),
    PREZES("Prezes",25000);

    private String nazwa;
    private double pensja;
    Stanowiska(String nazwa, double pensja) {
        this.nazwa = nazwa;
        this.pensja = pensja;
    }
    public double getPensja() {
        return pensja;
    }
    public String getNazwa() {
        return nazwa;
    }

}
class Pracownik{
    private String Imie;
    private String Nazwisko;
    private String Email;
    private String Firma;
    private Stanowiska Stanowisko;
    private Double Wynagrodzenie;

    public Pracownik(String imie, String firma, String nazwisko, Stanowiska stanowisko, String email) {
        this.Imie = Objects.requireNonNull(imie);
        this.Nazwisko = Objects.requireNonNull(nazwisko);
        this.Firma = Objects.requireNonNull(firma);
        this.Stanowisko = Objects.requireNonNull(stanowisko);
        this.Email = Objects.requireNonNull(email);
        this.Wynagrodzenie = stanowisko.getPensja();
    }

    public String getImie() {
        return Imie;
    }
    public void setImie(String imie) {
        Imie = imie;
    }
    public String getNazwisko() {
        return Nazwisko;
    }
    public void setNazwisko(String nazwisko) {
        Nazwisko = nazwisko;
    }
    public String getFirma() {
        return Firma;
    }
    public void setFirma(String firma) {
        Firma = firma;
    }
    public Stanowiska getStanowisko() {
        return Stanowisko;
    }
    public void setStanowisko(Stanowiska stanowisko) {
        this.Stanowisko = stanowisko;
        this.Wynagrodzenie = stanowisko.getPensja();
    }
    public Double getWynagrodzenie() {
        return Wynagrodzenie;
    }
    public String getEmail() {
        return Email;
    }
    public void setEmail(String email) {
        Email = email;
    }

    @Override
    public String toString() {
        return "Pracownik{" +
                "Imie='" + Imie + '\'' +
                ", Nazwisko='" + Nazwisko + '\'' +
                ", Email='" + Email + '\'' +
                ", Firma='" + Firma + '\'' +
                ", Stanowisko='" + Stanowisko + '\'' +
                ", Wynagrodzenie=" + Wynagrodzenie +
                '}';
    }
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Pracownik pracownik = (Pracownik) o;
        return Objects.equals(Email, pracownik.Email);
    }
    @Override
    public int hashCode() {
        return Objects.hashCode(Email);
    }
}


class System123 {
    private List<Pracownik> pracownicy = new ArrayList<>();


    public boolean dodajPracownika(Pracownik pracownik) {
        for(Pracownik p : pracownicy){
            if(p.getEmail().equals(pracownik.getEmail())){
                System.out.println("Pracownik z tym emailem juz istnieje!");
                return false;
            }
        }
        pracownicy.add(pracownik);
        return true;
    }


    public void pokazPracownikow(){
        if(pracownicy.isEmpty()){
            System.out.println("Brak pracownikow w systemie.");
            return;
        }
        for(Pracownik p : pracownicy){
            System.out.println(p);
        }
    }


    public List<Pracownik> szukajPoFirmie(String firma){
        List<Pracownik> firm = new ArrayList<>();
        for(Pracownik p : pracownicy){
            if(p.getFirma().equals(firma)){
                firm.add(p);
            }
        }
        return firm;
    }


    public Map<Stanowiska, List<Pracownik>> grupujPoStanowisku(){
        Map<Stanowiska, List<Pracownik>> mapa = new HashMap<>();
        for(Pracownik p : pracownicy){
            Stanowiska s = p.getStanowisko();
            mapa.putIfAbsent(s, new ArrayList<>());
            mapa.get(s).add(p);
        }
        return mapa;
    }


    public Map<Stanowiska, Integer> policzPracownikowNaStanowisku() {
        Map<Stanowiska, Integer> mapa = new HashMap<>();

        for (Pracownik p : pracownicy) {
            Stanowiska s = p.getStanowisko();
            mapa.put(s, mapa.getOrDefault(s, 0) + 1);
        }
        return mapa;
    }


    public double srednieWynagrodzenie() {
        if (pracownicy.isEmpty()) return 0.0;
        double suma = 0.0;
        for (Pracownik p : pracownicy) {
            suma += p.getWynagrodzenie();
        }
        return suma / pracownicy.size();
    }


    public Pracownik pracownikZNajwyzszaPensja() {
        if (pracownicy.isEmpty()) return null;
        Pracownik maxPracownik = pracownicy.get(0);
        for (Pracownik p : pracownicy) {
            if (p.getWynagrodzenie() > maxPracownik.getWynagrodzenie()) {
                maxPracownik = p;
            }
        }
        return maxPracownik;
    }
}