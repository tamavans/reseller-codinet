package es.gossan.telefonia.mm.reseller;

import static org.junit.Assert.assertTrue;

import java.util.Date;
import java.util.LinkedList;
import java.util.List;

import org.bson.types.ObjectId;
import org.junit.BeforeClass;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.aggregation.Aggregation;
import org.springframework.data.mongodb.core.aggregation.AggregationOperation;
import org.springframework.data.mongodb.core.aggregation.AggregationResults;
import org.springframework.data.mongodb.core.aggregation.LookupOperation;
import org.springframework.data.mongodb.core.query.BasicQuery;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.test.context.junit4.SpringRunner;

import es.gossan.telefonia.mm.reseller.app.BusinessException;
import es.gossan.telefonia.mm.reseller.app.RuleException;
import es.gossan.telefonia.mm.reseller.app.documents.Customer;
import es.gossan.telefonia.mm.reseller.app.documents.Line;
import es.gossan.telefonia.mm.reseller.app.documents.QueryLine;
import es.gossan.telefonia.mm.reseller.app.dto.it.movil.Bono;
import es.gossan.telefonia.mm.reseller.app.dto.it.movil.Product;
import es.gossan.telefonia.mm.reseller.app.repositories.CustomerRepository;
import es.gossan.telefonia.mm.reseller.app.services.cdrs.CDRService;
import es.gossan.telefonia.mm.reseller.app.services.it.movil.UtilsLineMMAPIService;

@RunWith(SpringRunner.class)
@SpringBootTest
public class ResellerApplicationTests {

    @Autowired
    private MongoTemplate mongoTemplate;
    @Autowired
    private CDRService cdrService;
    @Autowired
    private CustomerRepository customerRepository;
    @Autowired
    private UtilsLineMMAPIService utilsLineMMAPIService;
    @Autowired
    private es.gossan.telefonia.mm.reseller.app.services.it.movil.LineMMAPIService lineMMAPIService;
    @Autowired
    private es.gossan.telefonia.mm.reseller.app.services.it.movil.PortingLineMMAPIService portingLineMMAPIService;

    @BeforeClass
    public static void init() {
        org.apache.catalina.webresources.TomcatURLStreamHandlerFactory.getInstance();
    }

    @Test
    public void products() {
        try {
            List<Product> list = utilsLineMMAPIService.getProducts(Customer.builder().refClienteMasMovil("F4494100214").build(), false);
            if (list != null) {
                System.out.println("SIn portabilidad");
                for (Product p : list) {
                    System.out.println(p.getId());
                    System.out.print("Bonos Defecto:");
                    if (p.getDefaults() != null)
                        for (Bono b : p.getDefaults())
                            System.out.print(b.getId() + ", ");
                    System.out.println("");
                    System.out.print("Bonos Options: ");
                    if (p.getDefaults() != null)
                        for (Bono b : p.getOptions())
                            System.out.print(b.getId() + ", ");
                    System.out.println("");
                    System.out.println("---------------------------");

                }
            }

            list = utilsLineMMAPIService.getProducts(Customer.builder().refClienteMasMovil("F4494100214").build(), true);
            if (list != null) {
                System.out.println("Con portabilidad");
                for (Product p : list) {
                    System.out.println(p.getId());
                    if (p.getDefaults() != null)
                        for (Bono b : p.getDefaults())
                            System.out.println(b.getId());
                    System.out.println("---------------------------");
                }
            }
        } catch (RuleException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } catch (BusinessException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

    }

    // @Test
    public void contextLoads() {
    }

    // @Testn
    public void ftpCDRS() {
        // cdrService.recoveryCDRS();
        cdrService.downloadList().forEach(System.out::println);
    }

    // @Test
    public void consultaPortabilidad() {
        try {
            portingLineMMAPIService.cancelPortability(
                    Line.builder().customer(Customer.builder().refClienteMasMovil("F4494100177").build()).contract("840579").build());
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public void consultaLlamadas() {
        try {
            lineMMAPIService
                    .findLineDTO(Line.builder().customer(Customer.builder().refClienteMasMovil("F4494100045").build()).msisdns("670907651").build());
            lineMMAPIService.consumption(Line.builder().customer(Customer.builder().refClienteMasMovil("F4494100045").build()).msisdns("670766987")
                    .createDate(new Date()).build());
        } catch (RuleException | BusinessException e) {
            e.printStackTrace();
        }
    }

    // @Test
    public void find() {

        List<Line> lines = null;

        final List<AggregationOperation> aggregationOperations = new LinkedList<>();
        final LookupOperation lookupForHeader = LookupOperation.newLookup().from("customer").localField("customer_id").foreignField("_id")
                .as("customer");
        aggregationOperations.add(lookupForHeader);
        final Aggregation aggregatedQuery = Aggregation.newAggregation(aggregationOperations);

        // when
        final List<Line> line = mongoTemplate.aggregate(aggregatedQuery, Line.class, Line.class).getMappedResults();

        lines = mongoTemplate.find(new BasicQuery("{ msisdns: { $regex : /^33/i } }"), Line.class);
        lines = mongoTemplate.find(new BasicQuery("{ msisdns: '3333'}"), Line.class);
        lines = mongoTemplate.find(new BasicQuery("{ 'customer.name' : 'Pedro' }"), Line.class);
        // List<Line> lines = lineRepository.findAll(Example.of(Line.builder().msisdns("33").customer(Customer.builder().name("c").build()).build()));
        assertTrue(lines != null && !lines.isEmpty());

    }

    // @Test
    public void repository() {
        Criteria criteria = Criteria.where("domain.$id").is(new ObjectId("5dcd29a221ea2b02af3c60a6")).and("damain.name").is("pe");
        mongoTemplate.find(Query.query(criteria), Customer.class);
        mongoTemplate.find(Query.query(
                Criteria.where("domain.$id").is(new ObjectId("5dcd29a221ea2b02af3c60a6")).and("domain.connectionData.resellerId").is("F44941")),
                Customer.class);
    }

    public void lookup() {

        LookupOperation lookup = LookupOperation.newLookup().from("customer").localField("customerId").foreignField("_id").as("customer");

        // new GroupOperation(Fields.fields("listCustomer")).first(Aggregation.newAggregation(LookupOperation.newLookup().from("customer")
        // .localField("customerId").foreignField("_id").as("listCustomer")) )
        ;
        mongoTemplate.aggregate(Aggregation.newAggregation(
                LookupOperation.newLookup().from("customer").localField("customerId").foreignField("_id").as("listCustomer"),
                Aggregation.match(Criteria.where("listCustomer.name").is("Pedro"))), "line", QueryLine.class).getMappedResults();

        mongoTemplate.aggregate(Aggregation.newAggregation(
                LookupOperation.newLookup().from("customer").localField("customerId").foreignField("_id").as("listCustomer"),
                Aggregation.match(Criteria.where("listCustomer.name").regex("PE*", "i"))), "line", QueryLine.class).getMappedResults();

        mongoTemplate.aggregate(
                Aggregation.newAggregation(LookupOperation.newLookup().from("customer").localField("customerId").foreignField("_id").as("customer"),
                        Aggregation.match(Criteria.where("customer.name").is("Pedro"))
                // ,Aggregation.replaceRoot().withValueOf(ArrayOperators.ArrayElemAt.arrayOf("customer").elementAt(0))

                )

                , "line", Line.class).getMappedResults();

        AggregationResults<Line> result = mongoTemplate.aggregate(Aggregation.newAggregation(
                LookupOperation.newLookup().from("customer").localField("customerId").foreignField("_id").as("listCustomer"),
                Aggregation.match(Criteria.where("listCustomer.name").is("Pedro"))), "line", Line.class);

        List<Line> lines = result.getMappedResults();
        assertTrue(!lines.isEmpty());

    }

    public void queryChangeSim() {

        try {
            lineMMAPIService.statusChangeSim(Line.builder().msisdns("623229280").build());
        } catch (RuleException | BusinessException e) {
            e.printStackTrace();
        }
    }

}
