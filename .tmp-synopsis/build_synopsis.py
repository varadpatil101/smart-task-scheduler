from copy import deepcopy
from pathlib import Path
from docx import Document
from docx.enum.table import WD_TABLE_ALIGNMENT, WD_CELL_VERTICAL_ALIGNMENT
from docx.enum.text import WD_ALIGN_PARAGRAPH
from docx.oxml import OxmlElement
from docx.oxml.ns import qn
from docx.shared import Inches, Pt, RGBColor

ROOT = Path(r"C:\Users\Varad\OneDrive\Documents\DAA PROJECT - Planner")
REF = Path(r"C:\Users\Varad\Downloads\AU_Project_Synopsis_Format_AY2026_27.docx")
OUT = ROOT / "Smart_Task_Scheduler_Project_Synopsis.docx"

doc = Document(str(REF))
P = list(doc.paragraphs)

def replace(i, text, bold=False):
    p = P[i]
    p.clear()
    r = p.add_run(text)
    r.bold = bold
    return p

def blank(i):
    P[i].clear()

def after(paragraph, text="", style="Body Text", bold=False):
    new = OxmlElement("w:p")
    paragraph._p.addnext(new)
    p = type(paragraph)(new, paragraph._parent)
    p.style = style
    r = p.add_run(text)
    r.bold = bold
    return p

def add_cell_shading(cell, fill):
    tcPr = cell._tc.get_or_add_tcPr(); shd = OxmlElement('w:shd'); shd.set(qn('w:fill'), fill); tcPr.append(shd)

def add_table_borders(table):
    tblPr = table._tbl.tblPr
    borders = OxmlElement('w:tblBorders')
    for edge in ('top', 'left', 'bottom', 'right', 'insideH', 'insideV'):
        e = OxmlElement(f'w:{edge}'); e.set(qn('w:val'), 'single'); e.set(qn('w:sz'), '4'); e.set(qn('w:color'), 'D9D9D9'); borders.append(e)
    tblPr.append(borders)

def add_table_after(paragraph, headers, rows):
    table = doc.add_table(rows=1, cols=len(headers))
    table.alignment = WD_TABLE_ALIGNMENT.CENTER
    add_table_borders(table)
    for i, h in enumerate(headers):
        cell = table.rows[0].cells[i]; cell.text = h; add_cell_shading(cell, '1F4E78')
        for run in cell.paragraphs[0].runs: run.font.color.rgb = RGBColor(255,255,255); run.bold = True; run.font.size = Pt(9)
    for row_i, row in enumerate(rows):
        cells = table.add_row().cells
        for i, value in enumerate(row):
            cells[i].text = value; cells[i].vertical_alignment = WD_CELL_VERTICAL_ALIGNMENT.CENTER
            for run in cells[i].paragraphs[0].runs: run.font.size = Pt(9)
            if row_i % 2 == 1: add_cell_shading(cells[i], 'EAF2F8')
    paragraph._p.addnext(table._tbl)
    return table

# Cover page
replace(0, "SMART TASK SCHEDULER", True)
replace(1, "GREEDY ALGORITHMS AND DYNAMIC PROGRAMMING", True)
replace(4, "STUDENT NAME (ROLL NO.)\nSTUDENT NAME (ROLL NO.)\nSTUDENT NAME (ROLL NO.)", True)
replace(9, "PROF. GUIDE NAME", True)

# Main synopsis sections
replace(18, "Smart Task Scheduler: Greedy Algorithms and Dynamic Programming for Task Planning", True)
replace(19, "The proposed Smart Task Scheduler is a web-based planner for students and freelancers who must choose tasks under time and deadline constraints. It demonstrates how different algorithmic strategies affect the quality of a schedule. The system implements activity selection, weighted job scheduling, and job sequencing with deadlines, then explains when a greedy rule is optimal and when dynamic programming is necessary.")

replace(22, "Task scheduling is a common decision problem: limited time must be assigned to tasks with different durations, deadlines, and values. Simple heuristics are fast and intuitive, but may sacrifice total value when task profits differ. This project presents an interactive way to create tasks, visualize schedules, and compare algorithmic results. A Spring Boot backend stores tasks in MySQL and computes each schedule; a Thymeleaf interface presents selected tasks, timelines, dynamic-programming values, and comparison messages.")

replace(25, "The project aims to build a usable scheduling planner and a clear learning aid for Design and Analysis of Algorithms. Its objectives are to accept and validate task data; select the maximum number of compatible tasks using greedy activity selection; maximize compatible-task profit using weighted scheduling with dynamic programming; maximize profit for unit-time deadline jobs using greedy sequencing; compare greedy and DP outputs; verify small DP inputs using brute force; and visualize schedules, complexity, and benchmark runtimes. The scope is a single-user web application with integer time units and local MySQL persistence.")

replace(28, "Smart Task Scheduler is a full-stack web application that helps a student or freelancer decide which tasks to perform when time is limited. The user enters task name, start time, end time, optional deadline, profit or priority, and duration. The application solves three canonical scheduling problems: unweighted activity selection using earliest finish time, weighted job scheduling using dynamic programming and binary search, and job sequencing with deadlines using a greedy slot-allocation rule. A comparison screen executes greedy rules and dynamic programming on the same weighted task set and highlights cases where greedy is suboptimal. The interface displays selected tasks as timelines, a DP table, deadline slots, and runtime benchmarks. For inputs of up to twenty tasks, brute force provides a baseline to validate the DP solution. The project converts theoretical DAA concepts into an auditable planning tool while retaining deterministic tie handling and boundary-compatible tasks.")

replace(31, "Main Category: Application Development\nSub-category: Web and Mobile Development (Full-stack)", True)
for i in range(32,78): blank(i)

replace(79, "The workflow begins when a user adds tasks manually, imports JSON, or selects a sample data set. Input validation ensures that end time is greater than start time and that deadlines are positive. For activity selection, tasks are sorted by end time and each compatible task is selected. For weighted scheduling, tasks are sorted by end time, the most recent compatible task is located by binary search, and a DP recurrence computes the best profit before backtracking reconstructs the selected schedule. For deadline sequencing, jobs are sorted by decreasing profit and placed in the latest free time slot at or before their deadline. Results are returned through REST endpoints and shown as a timeline, DP table, or slot table. The comparison module contrasts two greedy rules with the optimal DP result and provides a conceptual explanation.")

replace(82, "Resources required include a computer with Java 21, Maven, Spring Boot, MySQL 8, a modern browser, and an IDE such as IntelliJ IDEA or VS Code. The application uses Java, Spring Boot, Thymeleaf, Lombok, Spring Data JPA, MySQL Connector/J, HTML, CSS, and JavaScript. The system is designed for academic demonstration and local deployment. Its limitations are that time is represented as integer units, deadline sequencing assumes each job takes one unit, the brute-force baseline is limited to twenty tasks, and schedules do not currently model dependencies, multiple people, recurring tasks, or changing real-world availability.")

replace(87, "Positive Impact of the Project on Society: The planner can improve personal time management and support algorithm literacy by showing why different scheduling choices lead to different outcomes. It encourages users to make transparent, evidence-based decisions instead of relying only on intuition.")
replace(89, "Negative Impact of the Project on Society: If a user treats profit as the only decision criterion, low-profit but important personal, academic, or wellbeing tasks may be neglected. The system should therefore be used as decision support, not as an automatic authority.")
replace(93, "Positive Impact of the Project on Environment: The application is digital and can reduce paper-based planning. Better scheduling may also reduce wasted effort and unnecessary repeated work.")
replace(95, "Negative Impact of the Project on Environment: Hosting and database use consume electricity. The prototype limits this impact by using a lightweight local architecture and avoiding unnecessary background processing.")

replace(98, "The project will follow professional engineering practices: validate all user input; protect database credentials through configuration rather than source code; use authenticated access if deployed beyond a local environment; avoid misleading algorithm claims; display limitations and complexity clearly; preserve user data during import/export; and test boundary cases, duplicate times, and invalid inputs. Any future collection of personal scheduling data must be minimised, secured, and used only with informed consent.")

replace(101, "Task planning, project management, and calendar products show the commercial relevance of the proposed scheduler. The following examples identify organisations whose products operate in related task-management or scheduling domains. The project is educational and does not claim to reproduce their proprietary functionality.")
for i in range(103,127): blank(i)
company_anchor = P[101]
companies = [
    ("Asana", "Relevance: Asana provides task and project coordination features. The project similarly represents tasks with value and timing data, but focuses on making scheduling-algorithm decisions visible.", "Application Summary: Its work-management platform organises tasks, timelines, and ownership across teams."),
    ("monday.com", "Relevance: monday.com is relevant because users organise work items, priorities, and deadlines. The proposed system adds an explicit DAA comparison between greedy and optimal choices.", "Application Summary: Its work-management products support planning, tracking, and coordination of team work."),
    ("Clockify", "Relevance: Clockify relates to the time-management dimension of the project. The scheduler uses time intervals and task duration to form conflict-free plans.", "Application Summary: Its products support time tracking, reporting, and planning around work activities."),
    ("Motion", "Relevance: Motion is associated with calendar-aware task planning. The proposed prototype explores the algorithmic core of selecting work under time constraints.", "Application Summary: Its product category combines task lists and calendar scheduling to help users plan work."),
    ("Atlassian", "Relevance: Atlassian's Jira ecosystem is relevant to prioritised software work. The project models a smaller, explainable version of selecting tasks with competing value and timing constraints.", "Application Summary: Jira is used by teams to plan, track, and manage work items in software projects.")]
last = company_anchor
for name, relevance, summary in companies:
    last = after(last, f"Company Name: {name}", "Heading 5", True)
    last = after(last, relevance, "Body Text")
    last = after(last, summary, "Body Text")

replace(128, "The proposed work is planned over six months. The finance requirement is modest because the development stack is open source; the main anticipated cost is optional cloud hosting and testing resources.")
planning = [
    ("1", "Problem study, requirements, literature review", "₹0"),
    ("2", "Database design, UI wireframe, project setup", "₹0"),
    ("3", "Activity selection and deadline scheduling modules", "₹0"),
    ("4", "Weighted DP, comparison, and brute-force validation", "₹0"),
    ("5", "Testing, benchmark analysis, import/export", "₹1,000"),
    ("6", "Documentation, review, demonstration, optional hosting", "₹2,000"),
]
add_table_after(P[128], ["Month", "Planned activity", "Estimated cost"], planning)
last = after(P[128], "Estimated total: ₹3,000 (optional deployment and testing provision). Development tools and local database software are open source.", "Body Text")

replace(131, "Future work can extend the scheduler with user accounts, multiple calendars, task dependencies, recurring tasks, multiple-resource scheduling, notification support, calendar integration, and role-based collaboration. Further algorithmic enhancements may include branch and bound, approximation methods, constraint programming, machine-learning assisted priority estimation, and multi-objective optimisation that balances profit with workload, wellbeing, and fairness. A cloud deployment can add secure backup, analytics, and controlled sharing while retaining privacy safeguards.")

replace(134, "The expected outcome is a functional web application that stores tasks in MySQL and produces correct, explainable schedules for all three stated problems. Users will be able to see selected and rejected tasks, compare greedy and DP profits, observe a deliberate counterexample where greedy is worse, inspect the DP table, and confirm small DP cases with brute force. The project will demonstrate that earliest-finish greedy selection is optimal for maximizing the count of compatible activities, whereas weighted scheduling requires dynamic programming to guarantee maximum profit.")

replace(140, "[1] T. H. Cormen, C. E. Leiserson, R. L. Rivest, and C. Stein, Introduction to Algorithms, 4th ed., MIT Press, 2022.")
replace(141, "[2] J. Kleinberg and E. Tardos, Algorithm Design, Pearson, 2006.")
replace(142, "[3] Spring, Spring Boot Reference Documentation, accessed October 2026.")
replace(143, "[4] Oracle, MySQL 8.0 Reference Manual, accessed October 2026.")
last = P[143]
last = after(last, "[5] Asana, Work Management Product Information, accessed October 2026.", "List Paragraph")
last = after(last, "[6] Atlassian, Jira Product Information, accessed October 2026.", "List Paragraph")

doc.core_properties.title = "Smart Task Scheduler Project Synopsis"
doc.core_properties.subject = "Project synopsis for Smart Task Scheduler"
doc.core_properties.author = "Student Name"
doc.save(str(OUT))
print(OUT)
