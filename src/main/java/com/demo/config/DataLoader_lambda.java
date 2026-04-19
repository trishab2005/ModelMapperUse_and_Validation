package com.demo.config;

import com.demo.entity.Student;
import com.demo.repository.StudentRepository;
import lombok.AllArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@AllArgsConstructor
public class DataLoader_lambda implements CommandLineRunner {

    private final StudentRepository studentRepository;

    @Override
    public void run(String... args) throws Exception {
        List.of(
                Student.builder().name("trisha").email("t@gmail.com").college("uem").mobile("1234").build(),
                Student.builder().name("tritiya").email("tri@gmail.com").college("hetc").mobile("4444").build(),
                Student.builder().name("sreeja").email("s@gmail.com").college("techno").mobile("3425").build(),
                Student.builder().name("amitava").email("amit@gmail.com").college("debarred").mobile("8937").build(),
                Student.builder().name("pritam").email("pri@gmail.com").college("xaviers").mobile("8373").build(),
                Student.builder().name("puchi").email("p@gmail.com").college("shikshayatan college").mobile("5554").build()
        ).forEach(studentRepository::save);
    }

    /*
    @Bean
    public CommandLineRunner test()
    {
        return (b)->
        {
            studentRepository.saveAll(List.of(
                    Student.builder().name("rupsa").email("r@gmail.com").college("hetc").mobile("1234").build(),
                    Student.builder().name("trisha").email("t@gmail.com").college("uem").mobile("3234").build(),
                    Student.builder().name("srija").email("sr@gmail.com").college("techno").mobile("5234").build(),
                    Student.builder().name("amitava").email("a@gmail.com").college("debarred").mobile("8234").build(),
                    Student.builder().name("bikashkumar").email("b@gmail.com").college("binay").mobile("9876").build()

            ));
            IO.println("-----------------dummy data saved-----------------------");

        };

    }
     */
}
