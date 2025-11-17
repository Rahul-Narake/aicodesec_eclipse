🚀 Features

Adds Run with AI CodeSec option to menu and toolbar

Prompts user for an API Key and securely stores it in Eclipse preferences

Reads active editor file content and scans it using selected AI model

Supports pluggable AI model clients (OpenAI, Gemini, Anthropic, etc.)

Fully extensible architecture for future providers

📦 Project Structure
com.aicodesec/
│
├── src/
│   ├── com.aicodesec.handlers/
│   ├── com.aicodesec.core/
│   ├── com.aicodesec/
│
├── plugin.xml
├── build.properties
├── META-INF/MANIFEST.MF
└── icons/run.png

🛠 Requirements

Eclipse IDE for RCP and RAP Developers (includes PDE)

Java 17+

Download Eclipse RCP here:
https://www.eclipse.org/downloads/packages/

🔧 Importing the Project (For Contributors)

Clone the repository:

git clone https://github.com/your-org/aicodesec-eclipse.git


Open Eclipse with PDE installed

Go to:

File → Import → Plug-in Development → Existing Plug-ins into Workspace


Select the project folder → Finish

▶️ Running the Plugin (Development Mode)

Open:

Run → Run Configurations…


Create a new:

Eclipse Application → New Configuration


Click Run

A new Eclipse instance will open with the plugin installed.

🧪 Testing the Plugin

In the runtime Eclipse instance, open any .java / .js / .py file

Click:

AI CodeSec → Run with AI CodeSec

or the toolbar button

Enter your API Key

Scan runs on the active file content

🔌 Adding Support for More AI Models

Create a class that implements the shared interface:

public class MyAIModelClient implements AIModelClient {
    private final String apiKey;

    public MyAIModelClient(String apiKey) {
        this.apiKey = apiKey;
    }

    @Override
    public String scan(String content) {
        return "Scan complete for " + content.length() + " chars";
    }
}


Register the new model inside the handler.

📦 Building the Plugin (JAR / ZIP)

Go to:

File → Export → Plug-in Development → Deployable plug-ins and fragments


Choose:

Directory or ZIP

Select your plugin

Click Finish

Users can install it by placing the ZIP/JAR inside:

Eclipse/dropins/

🤝 Contributing

Fork the repository

Create a feature branch

Commit your changes

Submit a pull request

📝 License

MIT License
