import pandas as pd

# Load dataset
df = pd.read_csv("student_performance.csv")

# Basic details
print(df.head())
print(df.describe())

# Correlation (numeric columns)
print(df.corr(numeric_only=True))

# Average marks by gender
if "gender" in df.columns and "final_score" in df.columns:
    print(df.groupby("gender")["final_score"].mean())

# Simple prediction model
from sklearn.model_selection import train_test_split
from sklearn.linear_model import LinearRegression

X = df.drop(columns=["final_score"])
y = df["final_score"]

# Convert categorical columns to dummies
X = pd.get_dummies(X, drop_first=True)

# Train-test split
X_train, X_test, y_train, y_test = train_test_split(X, y, test_size=0.2)

# Train model
model = LinearRegression()
model.fit(X_train, y_train)

# Evaluate
print("Model Score:", model.score(X_test, y_test))