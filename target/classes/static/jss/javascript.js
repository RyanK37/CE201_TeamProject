document.addEventListener('DOMContentLoaded', function() {
    // Get all dropdown buttons
    const dropdownBtns = document.querySelectorAll('.nav-dropdown-btn');

    // Add click event to each dropdown button
    dropdownBtns.forEach(btn => {
        btn.addEventListener('click', function () {
            console.log('clicked');
            const dropdownContent = this.nextElementSibling;
            console.log(dropdownContent);
            dropdownContent.classList.toggle('show');
            this.setAttribute('aria-expanded', dropdownContent.classList.contains('show'));

        });
    });

    // Close dropdowns when clicking outside
    window.addEventListener('click', function (event) {
        if (!event.target.matches('.nav-dropdown-btn') && !event.target.closest('.nav-dropdown-content')) {
            const dropdowns = document.querySelectorAll('.nav-dropdown-content');
            dropdowns.forEach(dropdown => {
                if (dropdown.classList.contains('show')) {
                    dropdown.classList.remove('show');
                    dropdown.previousElementSibling.setAttribute('aria-expanded', 'false');
                }
            });
        }
    });
})