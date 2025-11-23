package com.example.demo.bootstrap;

import com.example.demo.domain.InhousePart;
import com.example.demo.domain.OutsourcedPart;
import com.example.demo.domain.Part;
import com.example.demo.domain.Product;
import com.example.demo.repositories.OutsourcedPartRepository;
import com.example.demo.repositories.PartRepository;
import com.example.demo.repositories.ProductRepository;
import com.example.demo.service.OutsourcedPartService;
import com.example.demo.service.OutsourcedPartServiceImpl;
import com.example.demo.service.ProductService;
import com.example.demo.service.ProductServiceImpl;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

/**
 *
 *
 *
 *
 */
@Component
public class BootStrapData implements CommandLineRunner {

    private final PartRepository partRepository;
    private final ProductRepository productRepository;

    private final OutsourcedPartRepository outsourcedPartRepository;

    public BootStrapData(PartRepository partRepository, ProductRepository productRepository, OutsourcedPartRepository outsourcedPartRepository) {
        this.partRepository = partRepository;
        this.productRepository = productRepository;
        this.outsourcedPartRepository=outsourcedPartRepository;
    }

    @Override
    public void run(String... args) throws Exception {
    if (partRepository.count()==0 && productRepository.count()==0 && outsourcedPartRepository.count()==0) {
        // create 5 sample parts
        OutsourcedPart baseball =  new OutsourcedPart();
        baseball.setCompanyName("Rawlings");
        baseball.setName("Baseball");
        baseball.setInv(10);
        baseball.setPrice(5.0);
        baseball.setId(100L);
        baseball.setMinInventory(1);
        baseball.setMaxInventory(50);
        outsourcedPartRepository.save(baseball);

        OutsourcedPart baseballBat =  new OutsourcedPart();
        baseballBat.setCompanyName("Louisville Slugger");
        baseballBat.setName("Baseball Bat");
        baseballBat.setInv(10);
        baseballBat.setPrice(25.0);
        baseballBat.setId(200L);
        baseballBat.setMinInventory(1);
        baseballBat.setMaxInventory(50);
        outsourcedPartRepository.save(baseballBat);

        OutsourcedPart baseballGlove =  new OutsourcedPart();
        baseballGlove.setCompanyName("Rawlings");
        baseballGlove.setName("Baseball Glove");
        baseballGlove.setInv(10);
        baseballGlove.setPrice(35.0);
        baseballGlove.setId(300L);
        baseballGlove.setMinInventory(1);
        baseballGlove.setMaxInventory(50);
        outsourcedPartRepository.save(baseballGlove);

        InhousePart baseballCap =  new InhousePart();
        baseballCap.setName("Baseball Cap");
        baseballCap.setInv(10);
        baseballCap.setPrice(20.0);
        baseballCap.setId(400L);
        baseballCap.setMinInventory(1);
        baseballCap.setMaxInventory(50);
        partRepository.save(baseballCap);

        InhousePart baseballPants =  new InhousePart();
        baseballPants.setName("Baseball Pants");
        baseballPants.setInv(10);
        baseballPants.setPrice(40.0);
        baseballPants.setId(500L);
        baseballPants.setMinInventory(1);
        baseballPants.setMaxInventory(50);
        partRepository.save(baseballPants);

       /*
        OutsourcedPart o= new OutsourcedPart();
        o.setCompanyName("Western Governors University");
        o.setName("out test");
        o.setInv(5);
        o.setPrice(20.0);
        o.setId(100L);
        outsourcedPartRepository.save(o);
        OutsourcedPart thePart=null;
        List<OutsourcedPart> outsourcedParts=(List<OutsourcedPart>) outsourcedPartRepository.findAll();
        for(OutsourcedPart part:outsourcedParts){
            if(part.getName().equals("out test"))thePart=part;
        }

        System.out.println(thePart.getCompanyName());
        */
        List<OutsourcedPart> outsourcedParts = (List<OutsourcedPart>) outsourcedPartRepository.findAll();
        for (OutsourcedPart part : outsourcedParts) {
            System.out.println(part.getName() + " " + part.getCompanyName());
        }
        //Create 5 sample products
        Product bat_balls = new Product("Bat and Balls", 30.0, 10);
        Product bat_glove = new Product("Bat and Glove", 50.0, 10);
        Product glove_balls = new Product("Glove and Balls", 40.0, 10);
        Product cap_pants = new Product("Cap and Pants", 50.0, 10);
        Product glove_caps = new Product("Glove and Cap", 45.0, 10);
        productRepository.save(bat_balls);
        productRepository.save(bat_glove);
        productRepository.save(glove_balls);
        productRepository.save(cap_pants);
        productRepository.save(glove_caps);


        /*
        Product bicycle= new Product("bicycle",100.0,15);
        Product unicycle= new Product("unicycle",100.0,15);
        productRepository.save(bicycle);
        productRepository.save(unicycle);
        */
    }
        System.out.println("Started in Bootstrap");
        System.out.println("Number of Products"+productRepository.count());
        System.out.println(productRepository.findAll());
        System.out.println("Number of Parts"+partRepository.count());
        System.out.println(partRepository.findAll());

    }
}
