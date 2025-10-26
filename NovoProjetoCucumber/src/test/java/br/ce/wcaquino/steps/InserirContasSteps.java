package br.ce.wcaquino.steps;

import io.github.bonigarcia.wdm.WebDriverManager;
import junit.framework.Assert;
import java.io.File;
import java.io.IOException;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import io.cucumber.java.es.Dado;
import io.cucumber.java.it.Quando;
import io.cucumber.java.pt.Então;

public class InserirContasSteps {
	
	private WebDriver driver;

	@Dado("que estou acessando a aplicação")
    public void queEstouAcessandoAAplicacao() throws Throwable {
		WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://seubarriga.wcaquino.me/");
    }

    @Quando("informo o usuário {string}")
    public void informoOUsuario(String usuario) throws Throwable {
    	driver.findElement(By.id("email")).sendKeys(usuario);
    }

    @Quando("a senha {string}")
    public void aSenha(String senha) throws Throwable {
    	driver.findElement(By.name("senha")).sendKeys(senha);
    }

    @Quando("seleciono entrar")
    public void selecionoEntrar() throws Throwable {
        driver.findElement(By.tagName("button")).click();
    }

    @Então("visualizo a página inicial")
    public void visualizoAPaginaInicial() throws Throwable {
       String texto = driver.findElement(By.xpath("//div[@class='alert alert-success']")).getText();
        //div[@class='alert alert-success']")) - geralmente o xpath tem este formato, iniciando primeiro com a tag (button/div...)
        Assert.assertEquals("Bem vindo, rique!", texto);
    }

    @Quando("seleciono Contas")
    public void selecionoContas() throws Throwable {
    	driver.findElement(By.linkText("Contas")).click();
    }

    @Quando("seleciono Adicionar")
    public void selecionoAdicionar() throws Throwable {
    	driver.findElement(By.linkText("Adicionar")).click();
    }

    @Quando("informo a conta {string}")
    public void informoAConta(String conta) throws Throwable {
    	driver.findElement(By.id("nome")).sendKeys(conta);
    }

    @Quando("seleciono Salvar")
    public void selecionoSalvar() throws Throwable {
    	driver.findElement(By.tagName("button")).click();
    }

    @Então("a conta é inserida com sucesso")
    public void aContaÉInseridaComSucesso() throws Throwable {
        String texto = driver.findElement(By.xpath("//div[@class='alert alert-success']")).getText();
        Assert.assertEquals("Conta adicionada com sucesso!", texto);
    }

    @Então("sou notificado que o nome da conta é obrigatório")
    public void souNotificadoQueONomeDaContaEObrigatorio() throws Throwable {
    	String texto = driver.findElement(By.xpath("//div[@class='alert alert-danger']")).getText();
        Assert.assertEquals("Informe o nome da conta", texto);
    }
    
    @Então("sou notificado que já existe uma conta com esse nome")
    public void souNotificadoQueJaExisteUmaContaComEsseNome() throws Throwable {
    	String texto = driver.findElement(By.xpath("//div[@class='alert alert-danger']")).getText();
        Assert.assertEquals("Já existe uma conta com esse nome!", texto);
}
    @After(order = 1)
    public void screenshot(Scenario cenario) {
    	File file = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
    	try {
			FileUtils.copyFile(file, new File("target/screenshot/"+cenario.getId()+".jpg"));
		} catch (IOException e) {
			e.printStackTrace();
		}   			   			
    }
       
    @After(order = 0)
    public void fecharBrowser() {
    	driver.quit();	
    }
}