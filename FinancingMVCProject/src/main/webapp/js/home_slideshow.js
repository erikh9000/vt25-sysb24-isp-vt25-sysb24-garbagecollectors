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
    if (slideIndex >= $("#slideshowimages img").length) {
        slideIndex = 0;
    }
    showSlides(slideIndex);
}

function previousSlide() {
	slideIndex--;
    if (slideIndex < 0) {
        slideIndex = $("#slideshowimages img").length - 1;
    }
    showSlides(slideIndex);
}

function showSlides(n) {
	n = n + 1; // Adjust for 1-based index	
	
	//Current visible image and text:
	var currentImage = $("#slideshowimages img:visible");
	var currentText = $(".slideshowtext:visible");
	
	//Next image and text:
	var nextImage = $("#slideshowimage" + n);
    var nextText = $("#slideshowtext" + n);
	
	//Fade out current image and hide text:
	currentImage.fadeOut(250, function() {
        currentText.hide();
		nextText.show();
		
		//Fade in next image and show text once the fade out is complete:
		nextImage.fadeIn(250, function() {
        });
    });
}