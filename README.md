# Resume Builder Application

<div align="center">

**A Desktop Application for Creating Professional Resumes with Ease**

![Java](https://img.shields.io/badge/Java-ED8B00?style=flat-square&logo=java&logoColor=white)
![Swing](https://img.shields.io/badge/GUI-Swing-blue?style=flat-square)
![PDF](https://img.shields.io/badge/Export-PDF-red?style=flat-square)

---

</div>

## 📋 Project Overview

Resume Builder is a **desktop application** that enables users to create professional, formatted resumes effortlessly. With an intuitive graphical interface, users can input their personal information, qualifications, skills, and work experience—then generate a polished PDF resume with a single click.

This project demonstrates **core Java programming concepts**, **GUI development**, and **document generation**, making it an excellent portfolio piece for software developers.

---

## 🎯 Key Features

### 👤 Personal Information Input
- Full Name
- Email Address
- Contact Number
- Physical Address
- Professional Photo Upload

### 💼 Professional Details
- **Skills Section**: Add up to 4 key technical or professional skills
- **Education**: Input college/university name and qualifications
- **Work Experience**: Select and display work experience
- **References**: Automatically formatted reference section

### 📄 PDF Generation
- **One-Click PDF Export**: Generate a professionally formatted PDF resume
- **Smart Formatting**: Automatic styling with headers, sections, and tables
- **Image Integration**: Professional photo placement on the resume
- **High-Quality Output**: PDF file ready for job applications

### 🎨 User-Friendly GUI
- Clean, intuitive interface powered by Java Swing
- File chooser for easy image selection
- Real-time preview of uploaded photo
- Input validation to ensure all required fields are completed
- Success/Error message notifications

---

## 🛠️ Technology Stack

| Component | Technology | Purpose |
|-----------|-----------|---------|
| **Frontend** | Java Swing | GUI Components & User Interface |
| **PDF Generation** | iTextPDF Library | Professional PDF Document Creation |
| **Build Tool** | IntelliJ IDEA | Project Development Environment |
| **Language** | Java | Core Programming Language |

---

## 📁 Project Structure

```
JAVA-Resume-Builder/
├── src/
│   └── com/
│       └── company/
│           ├── Main.java              # Application Entry Point
│           ├── ResumeBuilder.java      # Main Application Logic
│           └── ResumeBuilder.form      # Swing Form Layout (XML)
├── ResumeBuilder.iml                   # IntelliJ Project Configuration
└── README.md                           # Project Documentation
```

### File Descriptions

| File | Description |
|------|-------------|
| **Main.java** | Entry point of the application that initializes the ResumeBuilder GUI |
| **ResumeBuilder.java** | Core application logic containing:<br>• GUI component initialization<br>• Event handling for button clicks<br>• Image processing and resizing<br>• PDF generation and file export |
| **ResumeBuilder.form** | XML-based Swing form definition created by IntelliJ Designer with all UI components |

---

## 🚀 Getting Started

### Prerequisites
- **Java Development Kit (JDK)** 8 or higher
- **IntelliJ IDEA** (Community or Ultimate Edition)
- **iTextPDF Library** (included in project dependencies)

### Installation & Setup

1. **Clone or Download the Project**
   ```bash
   git clone https://github.com/yourusername/JAVA-Resume-Builder.git
   cd JAVA-Resume-Builder
   ```

2. **Open in IntelliJ IDEA**
   - Launch IntelliJ IDEA
   - Click "Open" and select the `JAVA-Resume-Builder` folder
   - IntelliJ will automatically recognize it as a Java project

3. **Configure Project Structure** (if needed)
   - Go to File → Project Structure
   - Ensure JDK is properly configured
   - Verify the SDK is set to JDK 8 or higher

4. **Run the Application**
   - Right-click on `Main.java`
   - Select "Run 'Main.main()'"
   - The Resume Builder window will open

### Compilation (Alternative)
```bash
# Compile Java files
javac -cp "path/to/itext-core.jar:path/to/itext-layout.jar" src/com/company/*.java

# Run the application
java -cp ".:path/to/itext-core.jar:path/to/itext-layout.jar" com.company.Main
```

---

## 📖 How to Use

### Step 1: Enter Personal Information
- Click on the "Personal Information" section
- Fill in your full name, address, contact number, and email

### Step 2: Upload Your Photo
- Click the **"Select Image"** button
- Choose a professional photo from your computer (JPG or PNG)
- The preview will display in the application

### Step 3: Add Your Skills
- Enter up to 4 key skills in the Skills section
- Examples: "Java Programming", "Project Management", "Data Analysis"

### Step 4: Input Education Details
- Enter your college/university name
- Add your qualifications (degree, major, graduation year)

### Step 5: Specify Work Experience
- Select your work experience from the dropdown menu
- Choose from predefined options or add custom experience

### Step 6: Generate Resume
- Review all information is entered correctly
- Click the **"Generate Resume"** button
- The application will create a PDF file
- A success message will confirm generation
- Your resume is saved to: `C:\Users\YourUsername\Desktop\MyResume.pdf`

---

## 💡 Technical Highlights

### Core Concepts Demonstrated

#### 1. **Object-Oriented Programming (OOP)**
   - Encapsulation with private variables and public methods
   - Structured class design with clear responsibilities

#### 2. **GUI Development with Swing**
   - JFrame for application window
   - JPanel for layout organization
   - Various components: JTextField, JComboBox, JButton, JLabel
   - ActionListener for event handling
   - GridLayoutManager for responsive design

#### 3. **File I/O Operations**
   - JFileChooser for file selection dialog
   - FileOutputStream for writing PDF files
   - Image file handling and validation

#### 4. **Document Generation**
   - iTextPDF library integration
   - Table creation and formatting
   - Font and color styling
   - Image embedding in PDF
   - Multi-page document handling

#### 5. **Image Processing**
   - ImageIcon manipulation
   - Image scaling and resizing using `Image.getScaledInstance()`
   - Proper aspect ratio maintenance

#### 6. **Error Handling**
   - Try-catch exception handling
   - User feedback through JOptionPane dialogs
   - Input validation checks

---

## 📊 Code Quality & Best Practices

✅ **Clean Code Structure**
- Well-organized package structure (`com.company`)
- Descriptive variable names
- Proper use of Java naming conventions (camelCase)

✅ **User Experience**
- Input validation before processing
- User-friendly error messages
- Clear visual feedback
- Intuitive navigation flow

✅ **Functionality**
- Modular design with separate concerns
- Reusable image resizing method
- Professional PDF formatting
- Extensible architecture for future enhancements

---

## 🔧 Customization Guide

### Change Output Directory
Edit line in `ResumeBuilder.java`:
```java
String nameOfFile = "C:\\Users\\YourUsername\\Desktop\\MyResume.pdf";
```

### Modify PDF Formatting
- Adjust font sizes: Change values in `FontFactory.getFont()` calls
- Modify colors: Edit `BaseColor` parameters
- Add new sections: Follow existing patterns for additional content

### Add More Skills Fields
1. In `ResumeBuilder.form`: Add new JTextField components
2. In `ResumeBuilder.java`: Create new binding and add to PDF generation
3. Update GUI to display new fields

---

## 📈 Potential Enhancements

- ✨ **Multiple Resume Templates**: Add different professional designs
- 🌐 **Save as Multiple Formats**: Support for DOCX, HTML exports
- 🗂️ **Resume Management**: Save and load resume data
- 🎨 **Custom Themes**: User-selectable color schemes
- 📱 **Cloud Integration**: Save resumes to cloud storage
- 🔐 **Data Encryption**: Secure storage of personal information
- 📋 **Import/Export**: Support for importing from LinkedIn or existing documents

---

## 📝 Sample Usage Scenario

**John's Journey:**
1. Opens Resume Builder application
2. Enters personal information (Name: John Doe, Email: john@email.com)
3. Uploads professional headshot
4. Lists 4 skills: Java, Spring Boot, MySQL, REST APIs
5. Adds education: B.Tech in Computer Science from XYZ University
6. Selects work experience: "5 years in Software Development"
7. Clicks "Generate Resume"
8. Perfect PDF resume is created and ready to send to employers!

---

## 🤝 Contributing

Contributions are welcome! Here's how you can help:

1. **Fork** the repository
2. **Create** a feature branch (`git checkout -b feature/AmazingFeature`)
3. **Commit** your changes (`git commit -m 'Add AmazingFeature'`)
4. **Push** to the branch (`git push origin feature/AmazingFeature`)
5. **Open** a Pull Request

---

## 📜 License

This project is open-source and available under the **MIT License**.

---

## 👨‍💻 About the Developer

Created as a demonstration of Java desktop application development, this project showcases:
- Professional GUI development skills
- Document generation expertise
- Event-driven programming knowledge
- Clean code practices
- User-centered design thinking

**Perfect for:**
- Portfolio presentations
- Interview discussions
- Teaching Java GUI concepts
- Learning document generation

---

## 🐛 Troubleshooting

### Application Won't Start
- **Solution**: Ensure Java JDK 8+ is installed and properly configured
- Check File → Project Structure → Project SDK in IntelliJ

### PDF Not Generated
- **Solution**: Verify the output directory exists (C:\Users\YourUsername\Desktop\)
- Ensure all required fields are filled before generation
- Check that the image path is valid

### Image Not Displaying
- **Solution**: Use standard image formats (JPG or PNG)
- Ensure image file is less than 5MB
- Try re-selecting the image

### iTextPDF Library Not Found
- **Solution**: Add iTextPDF JAR files to project dependencies
- In IntelliJ: File → Project Structure → Libraries → Add JAR

---

## 📞 Support & Feedback

For issues, suggestions, or questions:
- Open an **Issue** on GitHub
- Provide detailed description and steps to reproduce
- Include screenshots if applicable

---

<div align="center">

**Built with ☕ Java and ❤️ Passion**

⭐ If you found this helpful, please give it a star!

</div>
