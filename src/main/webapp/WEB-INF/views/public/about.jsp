<jsp:include page="../common/header.jsp" />

<div style="background: var(--primary); padding: 5rem 10%; color: white; text-align: center;">
    <h1 style="font-size: 3rem; margin-bottom: 1rem;">Our Story</h1>
    <p style="font-size: 1.2rem; opacity: 0.9; max-width: 700px; margin: 0 auto;">Dedicated to connecting you with the finest local service providers in your community.</p>
</div>

<div style="padding: 5rem 10%; background: white;">
    <div style="display: grid; grid-template-columns: 1fr 1fr; gap: 4rem; align-items: center;">
        <div>
            <h2 style="font-size: 2rem; color: var(--dark); margin-bottom: 1.5rem;">Connecting Communities Through Quality Service</h2>
            <p style="color: var(--secondary); margin-bottom: 1.5rem; line-height: 1.8;">
                The Local Service Booking System (LSBS) was founded on a simple principle: finding a reliable professional should be as easy as ordering a meal. We've built a platform that bridges the gap between skilled experts and homeowners who value quality and reliability.
            </p>
            <p style="color: var(--secondary); line-height: 1.8;">
                Whether it's an emergency plumbing repair or a routine house cleaning, our mission is to ensure that every booking is handled with the utmost professionalism and care.
            </p>
        </div>
        <div style="height: 400px; border-radius: var(--radius); overflow: hidden; box-shadow: var(--shadow);">
            <img src="${pageContext.request.contextPath}/assets/img/team.png" alt="Our Team" style="width: 100%; height: 100%; object-fit: cover;">
        </div>
    </div>
</div>

<style>
    .value-card {
        background: white;
        padding: 3.5rem 2rem;
        border-radius: 20px;
        box-shadow: 0 4px 6px -1px rgba(0, 0, 0, 0.05), 0 2px 4px -1px rgba(0, 0, 0, 0.03);
        transition: transform 0.3s ease, box-shadow 0.3s ease, border-color 0.3s ease;
        border-top: 5px solid transparent;
    }
    .value-card:hover {
        transform: translateY(-15px);
        box-shadow: 0 20px 25px -5px rgba(0, 0, 0, 0.1), 0 10px 10px -5px rgba(0, 0, 0, 0.04);
    }
    .value-card.trust:hover { border-color: #3b82f6; }
    .value-card.speed:hover { border-color: #eab308; }
    .value-card.quality:hover { border-color: #10b981; }
    
    .icon-wrapper {
        width: 80px;
        height: 80px;
        border-radius: 50%;
        display: flex;
        align-items: center;
        justify-content: center;
        font-size: 2.5rem;
        margin: 0 auto 1.5rem;
        transition: transform 0.3s ease;
    }
    .value-card:hover .icon-wrapper { transform: scale(1.1); }
    
    .trust .icon-wrapper { background: #eff6ff; }
    .speed .icon-wrapper { background: #fefce8; }
    .quality .icon-wrapper { background: #ecfdf5; }
</style>

<div style="padding: 6rem 10%; background: #f8fafc; text-align: center;">
    <h2 style="font-size: 2.5rem; margin-bottom: 1rem; color: var(--dark);">Our Core Values</h2>
    <p style="color: var(--secondary); max-width: 600px; margin: 0 auto 4rem; font-size: 1.1rem;">These principles guide everything we do and how we deliver our services.</p>
    
    <div style="display: grid; grid-template-columns: repeat(3, 1fr); gap: 2.5rem;">
        <div class="value-card trust">
            <div class="icon-wrapper">
                <svg xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24" stroke="currentColor" style="width: 40px; height: 40px;">
                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 12l2 2 4-4m5.618-4.016A11.955 11.955 0 0112 2.944a11.955 11.955 0 01-8.618 3.04A12.02 12.02 0 003 9c0 5.591 3.824 10.29 9 11.622 5.176-1.332 9-6.03 9-11.622 0-1.042-.133-2.052-.382-3.016z" />
                </svg>
            </div>
            <h3 style="margin-bottom: 1rem; font-size: 1.5rem;">Trust</h3>
            <p style="color: var(--secondary); font-size: 1rem; line-height: 1.6;">Every professional on our platform is strictly verified for your peace of mind.</p>
        </div>
        <div class="value-card speed">
            <div class="icon-wrapper">
                <svg xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24" stroke="currentColor" style="width: 40px; height: 40px;">
                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M13 10V3L4 14h7v7l9-11h-7z" />
                </svg>
            </div>
            <h3 style="margin-bottom: 1rem; font-size: 1.5rem;">Speed</h3>
            <p style="color: var(--secondary); font-size: 1rem; line-height: 1.6;">Book a service in seconds and get your job done when you need it.</p>
        </div>
        <div class="value-card quality">
            <div class="icon-wrapper">
                <svg xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24" stroke="currentColor" style="width: 40px; height: 40px;">
                    <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M11.049 2.927c.3-.921 1.603-.921 1.902 0l1.519 4.674a1 1 0 00.95.69h4.915c.969 0 1.371 1.24.588 1.81l-3.976 2.888a1 1 0 00-.363 1.118l1.518 4.674c.3.922-.755 1.688-1.538 1.118l-3.976-2.888a1 1 0 00-1.176 0l-3.976 2.888c-.783.57-1.838-.197-1.538-1.118l1.518-4.674a1 1 0 00-.363-1.118l-3.976-2.888c-.784-.57-.38-1.81.588-1.81h4.914a1 1 0 00.951-.69l1.519-4.674z" />
                </svg>
            </div>
            <h3 style="margin-bottom: 1rem; font-size: 1.5rem;">Quality</h3>
            <p style="color: var(--secondary); font-size: 1rem; line-height: 1.6;">We hold our providers to the highest standards of workmanship.</p>
        </div>
    </div>
</div>

<jsp:include page="../common/footer.jsp" />
