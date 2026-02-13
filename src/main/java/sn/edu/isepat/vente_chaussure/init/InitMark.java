package sn.edu.isepat.vente_chaussure.init;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import sn.edu.isepat.vente_chaussure.entites.Mark;

@Component

public class InitMark implements CommandLineRunner {
    @Override
    public void run (String... argg) throws Exception{
        System.out.println("### initialisation des marks");
        Mark nike=new Mark();

    }
}
