import pandas as pd

data = {
    "Name": ["Asha", "Ravi", "Kiran"],
    "Maths": [85, 76, 92],
    "Science": [78, 88, 90]
}

df = pd.DataFrame(data)
print(df)