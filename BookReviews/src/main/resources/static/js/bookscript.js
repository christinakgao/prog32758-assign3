function getBook(id) {
	fetch("http://localhost:8080/books/" + id)
		.then(data => data.json())
		.then(function(data) {
			showBook(data);
			getReviews(id);
		});
}

function getReviews(id) {
	fetch("http://localhost:8080/reviews/" + id)
	.then(data => data.json())
	.then(function(reviews) {showReview(reviews)});
}

function showBook(bookdata) {
	var bookdetails = 
		"<br>Title: " + bookdata.title + "<br>Author(s): " + bookdata.authors;
		
	document.getElementById("bookdetails").innerHTML = bookdetails;
}

function showReview(reviews) {
	var reviewdetails = "<br>Reviews: ";
	if (reviews && reviews.length > 0) {
		reviewdetails += "<ul>";
		reviews.forEach(function(review) {
			reviewdetails += "<li>" + review.review + "</li>";
		});
		reviewdetails += "</ul>";
	} else {
		reviewdetails += "<p>No reviews yet.</p>";
	}
	
	document.getElementById("reviewlist").innerHTML = reviewdetails;
}