function getBook(id) {
	fetch("http://localhost:8080/books/" + id)
		.then(data => data.json())
		.then(function(data) {showBook(data);});
}

function showBook(bookdata) {
	var bookdetails = 
		"<br>Title: " + bookdata.title + "<br>Author(s): " + bookdata.authors;
		
	document.getElementById("bookdetails").innerHTML = bookdetails;
}