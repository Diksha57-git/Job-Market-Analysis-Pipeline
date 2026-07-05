import os
import streamlit as st
import pandas as pd
from sklearn.preprocessing import maxabs_scale

print(os.getcwd())

st.set_page_config(page_title="Job Market Insights", layout="wide")

st.title("💼 Data Science Job Market Analytics Engine")
st.markdown("------")

try:
    # Load the cleaned CSV
    data = pd.read_csv("../Data/cleaned_jobs.csv")

    data["Salary"] = pd.to_numeric(data["Salary"], errors="coerce").fillna(0)

    #Salary Range
    max_salary=int(data["Salary"].max())
    min_salary=int(data["Salary"].min())

    Salary_range=st.slider(
        'Select Your Desired Range Salary:',
        min_value=min_salary,
        max_value=max_salary,
        value=(min_salary, max_salary),
        step=1000,
    )


    # st.dataframe(filtered_data1)

    # Search box
    search_query = st.text_input(
        "🔍 Type a Job Title to Search (e.g., 'Scientist', 'Analyst', 'Engineer'):",
        ""
    )

    filtered_data=data[
        (data['Salary']>=Salary_range[0])&(data['Salary']<=Salary_range[1])
        ]

    # Filter data
    if search_query.strip():
        filtered_data = filtered_data[
            filtered_data["Job Title"].str.contains(search_query, case=False, na=False)
        ]
    # else:
    #     filtered_data = data

    # Display results
    if not filtered_data.empty:
        st.success(f"📋 Found {len(filtered_data)} matching job listings.")

        # Format salary nicely
        display_data = filtered_data.copy()

        display_data["Salary"] = display_data["Salary"].apply(
            lambda x: f"${x:,.0f}"
        )


        st.dataframe(display_data, use_container_width=True)

    else:
        st.warning("⚠️ No matching job listings found.")

except Exception as e:
    st.error(f"Could not load data pipeline values: {e}")