package br.ce.wcaquino.runners;

import org.junit.BeforeClass;
import org.junit.runner.RunWith;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import io.cucumber.junit.CucumberOptions.SnippetType;
import io.github.bonigarcia.wdm.WebDriverManager;

@RunWith(Cucumber.class)
@CucumberOptions(
		features = {"src/test/resources/Features/inserir_conta.feature"}, // Define onde o Cucumber vai procurar os arquivos .feature que descrevem os cenários.
		glue = {"br.ce.wcaquino.steps"}, // Indica onde o Cucumber vai procurar as classes Java que implementam os steps (@Dado, @Quando, @Então).
		tags = "not @ignore", // Filtra quais cenários serão executados com base nas tags no arquivo .feature.
		plugin = {"pretty", "html:target/report.html", "json:target/report.json"}, 
		// Define plugins de relatório que o Cucumber vai gerar.
		//"pretty" → imprime resultados legíveis no console.
		//"html:target/report.html" → gera um relatório HTML no diretório target.
		//"json:target/report.json" → gera arquivo JSON com detalhes dos testes (útil para CI/CD ou relatórios externos).
		monochrome = true, // Torna a saída no console mais legível, removendo caracteres estranhos ou códigos de cor.
		snippets = SnippetType.CAMELCASE, // Define o formato de sugestão de métodos quando algum step ainda não está implementado.
		dryRun = false // Controla se os testes serão realmente executados ou apenas verificados.
		)
public class RunnerTest {
	
	@BeforeClass
	public static void reset() {
		 WebDriverManager.chromedriver().setup();
	     WebDriver driver = new ChromeDriver();
	     driver.manage().window().maximize();
	     driver.get("https://seubarriga.wcaquino.me/");
	     driver.findElement(By.id("email")).sendKeys("rique.teste@automatizado.com.br");
	     driver.findElement(By.name("senha")).sendKeys("senhadorique");
	     driver.findElement(By.tagName("button")).click();
	     driver.findElement(By.linkText("reset")).click();
	     driver.quit();
}
}