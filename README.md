Student-Performance-Dataset

Implementation and analysis of a student performance dataset using Python for data cleaning, preprocessing, visualization, and predictive modeling.
CSA2001: Student Performance Analysis
Overview
This project explores a structured student performance dataset containing academic, demographic, and behavioral features. It applies Python-based data preprocessing, feature engineering, and ML models to understand key factors affecting student outcomes. Includes visual analysis, correlations, and prediction experiments.

Dataset Model
Tabular dataset with 500–1000 records.
Features include gender, study time, parental education, test scores, attendance, and extracurricular activities.
Target attribute: final performance score or grade category (A–F).
Installation & Dependencies
Python 3.8+ (tested on 3.12).
Install dependencies:
pip install -r requirements.txt
Libraries used: pandas, numpy, matplotlib, seaborn, scikit-learn.
Reproducibility ensured via: np.random.seed(42) and train_test_split(random_state=42).
Running the Analysis
1. Clone repository:
git clone https://github.com/yourusername/Student-Performance-Dataset.git
2. Run the analysis script:
python analyze.py
Outputs: cleaned dataset, feature statistics, correlation heatmaps, and model accuracy reports.
Includes visual plots: score distribution, demographic breakdown, study-hours impact.
Tests & Validation
Scripts validate missing values, numeric ranges, and categorical types.
Model evaluation includes accuracy, precision, recall, and confusion matrix.
Reproducibility maintained through fixed seeds for splitting and training.
Report & Demo
See report.pdf for dataset summary, preprocessing workflow, visual insights, and predictive model results.
Demo charts and visualizations available in visuals/ folder (distributions → correlations → model outcome plots).
Dataset File Format

CSV format with the following columns:
gender, age, parental_education, study_time, attendance, math_score, reading_score, writing_score, extracurricular, final_grade
