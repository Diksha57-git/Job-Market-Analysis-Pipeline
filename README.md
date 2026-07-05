# 💼 Job Market Analytics Pipeline

An end-to-end job analytics project that processes raw job listing data using a Java backend and visualizes the cleaned data through an interactive Streamlit dashboard.
---

## 🚀 Features

- 📄 Reads raw job listing data from a CSV file.
- 🧹 Cleans and validates inconsistent data using Java.
- 💰 Standardizes salary values for analysis.
- 🔍 Search jobs by title.
- 🎚️ Filter job listings by salary range.
- 📊 Displays cleaned data in an interactive Streamlit dashboard.
- ⚡ Handles missing and invalid records gracefully.

---

## 🛠️ Tech Stack

### Backend
- Java
- OpenCSV
- Object-Oriented Programming (OOP)

### Frontend
- Python
- Streamlit
- Pandas

### Tools
- IntelliJ IDEA
- Git
- GitHub

---

## 📂 Project Structure

```
Job-Market-Analysis-Pipeline/
│
├── Data/
│   ├── raw_data.csv
│   └── cleaned_jobs.csv
│
├── JavaBackend/
│   ├── Main.java
│   ├── FilePipeline.java
│   ├── DataValidator.java
│   └── Job.java
│
├── PythonAnalysis/
│   └── analytics.py
│
├── lib/
│   ├── opencsv-5.9.jar
│   └── commons-lang3-3.14.0.jar
│
├── .gitignore
└── README.md
```

---

## ⚙️ How It Works

### Step 1: Data Cleaning (Java)

The Java backend:

- Reads the raw CSV dataset.
- Validates each record.
- Cleans text fields.
- Processes salary values.
- Removes invalid records.
- Generates a cleaned CSV file.

Output:

```
Data/cleaned_jobs.csv
```

---

### Step 2: Data Visualization (Python)

The Streamlit application:

- Loads the cleaned CSV.
- Displays job listings in an interactive table.
- Allows searching by job title.
- Filters jobs using a salary range slider.
- Provides an easy way to explore job market data.

---

## ▶️ Running the Project

### 1. Clone the repository

```bash
git clone https://github.com/Diksha57-git/Job-Market-Analysis-Pipeline.git
```

### 2. Run the Java Pipeline

Compile and execute the Java backend to generate the cleaned dataset.

### 3. Install Python Dependencies

```bash
pip install pandas streamlit
```

### 4. Run the Dashboard

Navigate to the PythonAnalysis folder.

```bash
cd PythonAnalysis
```

Run:

```bash
streamlit run analytics.py
```

---

## 📚 Key Concepts Used

- Object-Oriented Programming
- File Handling
- CSV Processing
- Data Cleaning
- Data Validation
- Exception Handling
- Java Collections
- Streamlit Dashboard Development
- Data Filtering
- Pandas Data Processing

---

## 🔮 Future Improvements

- Company-based filtering
- Location-based filtering
- Salary distribution charts
- Interactive visualizations
- Export filtered data to CSV
- Job market trend analysis

---

## 👩‍💻 Author

**Diksha**

GitHub: https://github.com/Diksha57-git

LinkedIn: linkedin.com/in/diksha-tanwar-846a7237a
