# Step 1: Download JDK
Go to: https://www.oracle.com/java/technologies/downloads/
Download 21 JDK (Windows x64 Installer)

# Step 2: Install JDK
Run the installer
Follow default steps
Note installation path (e.g., C:\Program Files\Java\jdk-21)

# Step 3: Set Environment Variables
➤ JAVA_HOME
Go to: System Properties → Environment Variables
Add new variable:
Name: JAVA_HOME
Value: JDK path

➤ PATH
Edit Path variable
Add: %JAVA_HOME%\bin

# Step 4: Verify Installation

Open Command Prompt:
java -version
javac -version

# Step 5: Install JRE (Optional)
JDK already includes JRE

# Screenshots