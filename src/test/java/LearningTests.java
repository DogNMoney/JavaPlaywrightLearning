import Core.BasicTestsFixture;
import PageObjects.MainPage;
import com.microsoft.playwright.*;
import org.testng.annotations.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class LearningTests extends BasicTestsFixture {

    @Test
    public void testTitle() {
        //Arrange
        page.navigate("https://www.youtube.com/");
        MainPage mainPage = new MainPage(page);

        //Act
        mainPage.searchMovie("Szachowy Mentor");

        //Assert
        assertThat(page.url()).contains("https://www.youtube.com/results?search_query=Szachowy+Mentor");
    }
}
