package com.chatbot;

import com.google.adk.agents.LlmAgent;
import com.google.adk.web.AdkWebServer;
import com.google.adk.tools.GoogleSearchTool;
import com.google.adk.tools.GoogleMapsTool;

/**
 * Hello world!
 *
 */
public class App {

    public static void main(String[] args) {
        // AdkWebServer.start(
        //         LlmAgent.builder()
        //                 .name("researcher")
        //                 .instruction("""
        //   You are a researcher. Use google_search tool for latest info.
        //   Summarize concisely for users.
        //   """)
        //                 .model("gemini-2.5-flash")
        //                 .tools(new GoogleMapsTool(), new GoogleSearchTool()
        //                 ) // Adds search 

        //                 .build()
        // );
//         LlmAgent agent = LlmAgent.builder()
//                 .name("researcher")
//                 .instruction("""
//   You are a researcher. Use google_search tool for latest info.
//   Summarize concisely for users.
//   """)
//                 .model("gemini-2.5-flash")
//                 .tools(new GoogleMapsTool(), new GoogleSearchTool()
//                 ) // Adds search 
//                 .build();
//         System.out.println();
    }

}
