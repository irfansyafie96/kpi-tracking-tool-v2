# Software Requirements Specification (SRS): BA/QA KPI Tracking Tool

## 1. System Overview & Architecture

- **Purpose:** A lightweight internal web application for Project Managers (PMs) to evaluate the performance of Business Analysts (BAs) and Quality Assurance (QAs) based on a standardized 18-metric KPI framework[cite: 93]. The system also provides a dashboard for the Project Director (PD) to monitor overall performance[cite: 94].
- **Authentication:** Open-access ("No-Login" system)[cite: 95]. Users self-select their role (PM or PD) upon entering the application[cite: 95].
- **Tech Stack:**
  - **Frontend:** React (Handles UI, dynamic form state, and client-side validation)[cite: 96].
  - **Backend:** Java Spring Boot (REST API, calculation engine, and business logic)[cite: 97].
  - **Database:** PostgreSQL[cite: 98].

### 1.1 Core Data Hierarchy

To ensure accurate data mapping and user experience, the system's evaluation logic follows a strict 3-tier hierarchy[cite: 99]:

1.  **Key Result Area (KRA):** The overarching category or "theme" of performance being evaluated (e.g., Lead Discovery)[cite: 99].
2.  **Metric:** The specific question, action, or deliverable the PM must score (e.g., % of requirements ready before dev starts)[cite: 100].
3.  **Evidence:** The tangible proof, document, or system the PM must review to determine the score for the Metric (e.g., BRD / FSD)[cite: 101].

---

## 2. User Roles & Workflows

### Project Director (PD) - _The Administrator & Viewer_

- **Create Projects:** The PD is the only role authorized to create a new project by entering a "Project Name"[cite: 102].
- **Monitor Performance:** The PD views the global dashboard to see the final graded performance of all BA/QA staff across the company[cite: 103].

### Project Manager (PM) - _The Evaluator_

- **Manage Rosters:** The PM selects an existing project (created by the PD) and adds team members (BA or QA names) to it[cite: 104].
- **Submit Evaluations:** The PM fills out the mandatory performance evaluation forms for the team members they oversee[cite: 105].

---

## 3. Core Modules & User Interface

### Module A: The Landing Screen

A simple entry page with two main action buttons[cite: 106]:

1.  **"Enter as Project Director"** [cite: 106]
2.  **"Enter as Project Manager"** [cite: 106]

### Module B: The PM Evaluation Input Screen

- **Setup:** The PM selects the Project, selects the Member, and enters their own name as the Evaluator[cite: 106].
- **The Form Structure:** The evaluation form is visually grouped into the 6 Key Result Areas (KRAs)[cite: 107].
  - Under each KRA header, the specific Metrics are listed[cite: 108].
  - Next to each Metric, the system explicitly displays the required Evidence the PM needs to review to answer the question[cite: 109].
- **Mandatory Completion:** The system enforces that all 18 individual metrics must be scored before the "Submit" button becomes active[cite: 110].
- **Inline Rubric (1-4):** For every single metric, the PM will see four radio buttons (1, 2, 3, 4)[cite: 111]. The specific grading guideline text (pulled from the KPI Rating Guide) is displayed directly next to or below each number so the PM knows exactly what warrants that score[cite: 112].
- **Evidence/Remarks Input:** A mandatory text field beneath each metric for the PM to paste links (e.g., Redmine tickets, OneDrive documents) or type remarks justifying the given score[cite: 113].

### Module C: The Project Director Dashboard

- **Dynamic Filters:** Dropdowns at the top to filter the dashboard by Project and Employee Name[cite: 114].
- **Score Summary:** Displays the final calculated score (out of 4.0) and the corresponding label (Outstanding, Good, Average, or Poor)[cite: 115].
- **Visual Breakdown:** A visual chart (e.g., radar chart or bar graph) displaying the employee's score across the 6 different KRAs to instantly spot strengths and weaknesses[cite: 116].
- **Detailed Breakdown (Read-Only):** A data table below the charts showing exactly what the PM submitted: the metric, the 1-4 score given, and the submitted evidence/remarks[cite: 117].

---

## 4. System Calculation Logic (Backend Engine)

When the PM clicks "Submit", the Spring Boot backend processes the final grading[cite: 118]:

1.  Multiplies the PM's integer score (1-4) by the metric's specific percentage weight (e.g., a score of 3 \* 0.05 weight = 0.15 points)[cite: 118].
2.  Sums all 18 weighted scores to produce a Total_Score out of 4.0[cite: 119].
3.  Automatically maps the Total_Score to a Performance_Rating label[cite: 120]:
    - **3.50 – 4.00:** Outstanding [cite: 120]
    - **3.00 – 3.49:** Good [cite: 120]
    - **2.00 – 2.99:** Average [cite: 120]
    - **1.00 – 1.99:** Poor [cite: 120]

---

## 5. PostgreSQL Database Schema Requirements

To support this application, the following relational tables are required in PostgreSQL:

1.  **`projects` Table** [cite: 121]
    - `id` (Primary Key) [cite: 121]
    - `project_name` (String) [cite: 121]
    - `created_at` (Timestamp) [cite: 121]
2.  **`project_members` Table** [cite: 121]
    - `id` (Primary Key) [cite: 121]
    - `project_id` (Foreign Key -> projects.id) [cite: 121]
    - `member_name` (String) [cite: 121]
    - `role` (String - "BA" or "QA") [cite: 121, 122]
3.  **`evaluations` Table** [cite: 122]
    - `id` (Primary Key) [cite: 122]
    - `member_id` (Foreign Key -> project_members.id) [cite: 122]
    - `evaluator_name` (String) [cite: 122]
    - `final_score` (Decimal/Float, e.g., 3.45) [cite: 122]
    - `performance_rating` (String, e.g., "Good") [cite: 122]
    - `evaluation_date` (Timestamp) [cite: 122]
4.  **`evaluation_details` Table** (Stores the 18 specific answers per evaluation) [cite: 122]
    - `id` (Primary Key) [cite: 123]
    - `evaluation_id` (Foreign Key -> evaluations.id) [cite: 123]
    - `kra_name` (String, e.g., "Lead Discovery") [cite: 123]
    - `metric_name` (String, e.g., "% of requirements ready") [cite: 123]
    - `evidence_reviewed` (String, e.g., "BRD / FSD") [cite: 123]
    - `score_given` (Integer 1-4) [cite: 123]
    - `evidence_remarks` (Text) [cite: 123]
