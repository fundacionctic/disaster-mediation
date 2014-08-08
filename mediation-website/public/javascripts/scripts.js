$( ".accordion" ).click(function() {
	$(this).next('div').slideToggle();
	return true;
});

