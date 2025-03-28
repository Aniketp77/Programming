// let body=document.body
// let div =document.createElement('div');

// div.style.backgroundColor="red"
// div.style.textAlign="center"

// div.innerHTML+=<h1>welcome</h1>
// body.appendChild(div)

// Create the root element
const root = document.createElement('div');
root.id = 'root';
document.body.appendChild(root);

// Add a title to the page
const title = document.createElement('h1');
title.textContent = 'Welcome to My JavaScript Page';
root.appendChild(title);

// Add a paragraph
const paragraph = document.createElement('p');
paragraph.textContent = 'This HTML page was generated entirely using JavaScript.';
root.appendChild(paragraph);

// Add a list
const list = document.createElement('ol');
const items = ['JavaScript', 'HTML', 'CSS'];
items.forEach(item => {
  const listItem = document.createElement('li');
  listItem.textContent = item;
  list.appendChild(listItem);
});
root.appendChild(list);

// Add a button with an event listener
const button = document.createElement('button');
button.textContent = 'Click Me';
button.onclick = () => alert('Hello from JavaScript!');
root.appendChild(button);

// Apply some basic styles
document.body.style.fontFamily = 'Arial, sans-serif';
root.style.textAlign = 'center';
root.style.marginTop = '50px';


//



// Create a container for the table
const container = document.createElement('div');
document.body.appendChild(container);

// Create the table element
const table = document.createElement('table');
table.style.borderCollapse = 'collapse';
table.style.width = '50%';
table.style.margin = '20px auto';
table.style.textAlign = 'center';

// Add a table header
const headers = ['ID', 'Name', 'Age'];
const thead = document.createElement('thead');
const headerRow = document.createElement('tr');
headers.forEach(headerText => {
  const th = document.createElement('th');
  th.textContent = headerText;
  th.style.border = '1px solid #000';
  th.style.padding = '10px';
  th.style.backgroundColor = '#f2f2f2';
  headerRow.appendChild(th);
});
thead.appendChild(headerRow);
table.appendChild(thead);

// Add table body
const tbody = document.createElement('tbody');
const data = [
  { id: 1, name: 'aniket', age: 25 },
  { id: 2, name: 'vishal', age: 30 },
  { id: 3, name: 'adarsh', age: 22 }
];

data.forEach(item => {
  const row = document.createElement('tr');
  Object.values(item).forEach(value => {
    const td = document.createElement('td');
    td.textContent = value;
    td.style.border = '1px solid #000';
    td.style.padding = '10px';
    row.appendChild(td);
  });
  tbody.appendChild(row);
});

table.appendChild(tbody);
container.appendChild(table);
