package com.example.jnode;

import org.graalvm.polyglot.Context;
import org.graalvm.polyglot.Source;
import org.graalvm.polyglot.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Collectors;

@RestController
public class Demo {
    @GetMapping("/hello")
    public String hello() throws Exception  {

        try (Context context = Context.newBuilder("js")
                .allowAllAccess(true)
                .allowExperimentalOptions(true)
                .option("engine.WarnInterpreterOnly", "false")
                .build();) {
//            Value result = context.eval("node", "console.log('Hello from GraalVM Node');");
            context.eval("js", "console.log('Hello from GraalVM JavaScript');");

//            Context contextOne = Context.newBuilder("js")
//                    .allowAllAccess(true)
//                    .option("js.node", "true")  // MUST be enabled
//                    .option("js.commonjs-require", "true")
//                    .option("js.commonjs-require-cwd", "/Users/arun-16756/Home/java/jnode/node_manager")
//                    .build();
//
//
//            String jsCode = """
//    const chalk = require('chalk');
//    console.log(chalk.green("SUCCESS using Node.js inside Java!"));
//""";
//
//            contextOne.eval("js", jsCode);


            return "<!DOCTYPE html><html><body>" + "asdc"+ "</body></html>";
        }
        catch (Exception e){
            System.out.printf("Error executing JS: %s\n", e.getMessage());
            e.printStackTrace();
            return  "Error executing JS";
        }

    }
}