var slideIndex = 0;
var slideshowInterval;

$(document).ready(function() {
    // Set up the next and previous buttons:
    $("#next").click(function() {
        resetSlideshowInterval();
        nextSlide();
    });
    
    $("#prev").click(function() {
		resetSlideshowInterval();
        previousSlide();
    });
    
    // Set up the slideshow to change automatically every 5 seconds:
    slideshowInterval = setInterval(function() {
        nextSlide();
    }, 5000);
});

function resetSlideshowInterval() {
    clearInterval(slideshowInterval);
    slideshowInterval = setInterval(function() {
        nextSlide();
    }, 5000);
}

function nextSlide() {
	slideIndex++;
    if (slideIndex >= $('#slideshowimages img').length) {
        slideIndex = 0;
    }
    showSlides(slideIndex);
}

function previousSlide() {
	slideIndex--;
    if (slideIndex < 0) {
        slideIndex = $('#slideshowimages img').length - 1;
    }
    showSlides(slideIndex);
}

function showSlides(n) {
	n = n + 1; // Adjust for 1-based index
	
    var i;
    var slides = $('#slideshowimages img');	
    for (i = 1; i <= slides.length; i++) {
		//Hide all images and text:
        $("#slideshowimage" + i).hide();
		$("#slideshowtext" + i).hide();
    }

	//Show the current image and text:
    $("#slideshowimage" + n).show();
	$("#slideshowtext" + n).show();    
}