document.addEventListener('DOMContentLoaded', () => {
    // Utilisation des sélecteurs plus modernes et optimisés
    const initBootstrapComponents = () => {
        // Initialiser tous les tooltips
        document.querySelectorAll('[data-bs-toggle="tooltip"]').forEach(el => {
            new bootstrap.Tooltip(el);
        });

        // Initialiser tous les popovers
        document.querySelectorAll('[data-bs-toggle="popover"]').forEach(el => {
            new bootstrap.Popover(el);
        });
    };

    // Animation des cartes avec IntersectionObserver pour améliorer les performances
    const setupCardAnimations = () => {
        const cards = document.querySelectorAll('.card');

        if (!cards.length) return;

        // Utiliser IntersectionObserver pour animer les cartes lorsqu'elles entrent dans la vue
        const observer = new IntersectionObserver((entries) => {
            entries.forEach(entry => {
                if (entry.isIntersecting) {
                    entry.target.classList.add('fade-in');
                    observer.unobserve(entry.target);
                }
            });
        }, {
            threshold: 0.1,
            rootMargin: '0px 0px -50px 0px'
        });

        cards.forEach(card => {
            // Toujours gérer les événements de survol
            card.addEventListener('mouseenter', () => {
                card.style.transform = 'translateY(-5px)';
                card.style.boxShadow = var(--shadow-lg);
            });

            card.addEventListener('mouseleave', () => {
                card.style.transform = 'translateY(0)';
                card.style.boxShadow = var(--shadow-sm);
            });

            // Observer pour l'animation d'entrée
            observer.observe(card);
        });
    };

    // Ajouter un effet de défilement fluide pour les ancres
    const setupSmoothScroll = () => {
        document.querySelectorAll('a[href^="#"]').forEach(anchor => {
            anchor.addEventListener('click', function(e) {
                e.preventDefault();
                const targetId = this.getAttribute('href');
                if (targetId === '#') return;

                const targetElement = document.querySelector(targetId);
                if (targetElement) {
                    window.scrollTo({
                        top: targetElement.offsetTop - 70,
                        behavior: 'smooth'
                    });
                }
            });
        });
    };

    // Lazy loading pour les images
    const setupLazyLoading = () => {
        if ('loading' in HTMLImageElement.prototype) {
            // Si le navigateur prend en charge le lazy loading natif
            document.querySelectorAll('img[data-src]').forEach(img => {
                img.src = img.dataset.src;
                img.loading = 'lazy';
            });
        } else {
            // Fallback pour les navigateurs qui ne prennent pas en charge le lazy loading
            const lazyImageObserver = new IntersectionObserver((entries) => {
                entries.forEach(entry => {
                    if (entry.isIntersecting) {
                        const lazyImage = entry.target;
                        lazyImage.src = lazyImage.dataset.src;
                        lazyImageObserver.unobserve(lazyImage);
                    }
                });
            });

            document.querySelectorAll('img[data-src]').forEach(img => {
                lazyImageObserver.observe(img);
            });
        }
    };

    // Valider les formulaires côté client
    const setupFormValidation = () => {
        const forms = document.querySelectorAll('.needs-validation');

        forms.forEach(form => {
            form.addEventListener('submit', event => {
                if (!form.checkValidity()) {
                    event.preventDefault();
                    event.stopPropagation();
                }

                form.classList.add('was-validated');
            });
        });
    };

    // Exécuter toutes les fonctions d'initialisation
    initBootstrapComponents();
    setupCardAnimations();
    setupSmoothScroll();
    setupLazyLoading();
    setupFormValidation();
});