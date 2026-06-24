import org.springframework.boot.test.context.SpringBootTest;
import org.junit.jupiter.api.Test;
import com.pranav.bfhl_api.service.BfhlServiceImpl;
import com.pranav.bfhl_api.dto.RequestDTO;
import com.pranav.bfhl_api.dto.ResponseDTO;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
public class BfhlServiceTest {

    @Test
    void testExampleA(){

        BfhlServiceImpl service =
                new BfhlServiceImpl();

        RequestDTO request =
                new RequestDTO();

        request.setData(
            List.of("a","1","334","4","R","$")
        );

        ResponseDTO response =
                service.process(request);

        assertEquals(
                "339",
                response.getSum()
        );
    }
}