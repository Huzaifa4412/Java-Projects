
# AI Chatbot

This repository contains the source code for an AI chatbot built using the Google AdK framework.

![alt text](image.png)

## Project Structure

The project structure is as follows:

- `src/main/java/com/chatbot/`: Contains the Java source code for the chatbot.
  - `AgentCliRunner.java`: The main class that runs the chatbot in a command-line interface.
  - `App.java`: The main class that starts the chatbot.
  - `HelloTimeAgent.java`: The agent class that provides a tool to get the current time.
- `env.bat`: The environment variables file for the chatbot.
- `target/`: Contains the compiled classes and other build artifacts.
- `src/test/java/com/chatbot/AppTest.java`: The test class for the `App` class.

## Getting Started

To get started with the chatbot, follow these steps:

1. Set up the environment variables by copying the content of `env.bat` into a new file named `.env` in the root directory of the project.

2. Build the project using a Java build tool like Maven or Gradle.

3. Run the chatbot by executing the `AgentCliRunner` class.

## Usage

The chatbot can be interacted with in a command-line interface. Here's how to use it:

1. Open a terminal or command prompt.

2. Navigate to the root directory of the project.

3. Run the chatbot by executing the following command:

   ```shell
   mvn compile exec:java -Dexec.mainClass="com.example.agent.AgentCliRunner"
   ```
   or
   ```shell
   mvn compile exec:java
   ```

4. Start interacting with the chatbot by typing messages and pressing Enter. The chatbot will respond with relevant information.

5. To quit the chatbot, type "quit" and press Enter.

## Dependencies

The chatbot uses the following dependencies:

- `com.google.adk.agents`: Provides the necessary classes for building AI agents.
- `com.google.adk.runner`: Provides the necessary classes for running AI agents.
- `com.google.genai.types`: Provides the necessary types for working with AI responses.
- `io.reactivex.rxjava3`: Provides reactive programming support.

## Testing

To run the tests, execute the following command:

```shell
mvn test
```

## Contributing

Contributions are welcome! If you find any issues or have suggestions for improvement, please open an issue or submit a pull request.

## License

This project is licensed under the MIT License. See the [LICENSE](LICENSE) file for details.

I hope this helps! Let me know if you have any further questions.
