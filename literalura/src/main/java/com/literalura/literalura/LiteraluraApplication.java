package com.literalura.literalura;

import com.literalura.literalura.principal.Principal;
import com.literalura.literalura.repository.AutorRepository;
import com.literalura.literalura.repository.LivroRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@LiteraluraApplication
public class LiteraluraApplication {

	public static void main(String[] args) {
		SpringApplication.run(LiteraluraApplication.class, args);
	}

	ConfigurableApplicationContext context =
			SpringApplication.run(LiteraluraApplication.class,args);

	LivroRepository livroRepo=context.getBean(LivroRepository.class);
	AutorRepository autorRepo=context.getBean(AutorRepository.class);

	Principal principal=new Principal(livroRepo,autorRepo);

        principal.exibeMenu();
}

