<jsp:include page="WEB-INF/views/common/header.jsp" />

<!-- Hero Section -->
<div style="position: relative; height: 80vh; min-height: 500px; background: linear-gradient(135deg, #1e3a8a 0%, #2563eb 100%); display: flex; align-items: center; justify-content: center; text-align: center; padding: 0 10%; color: white; overflow: hidden;">
    <div style="z-index: 10; max-width: 800px; display: flex; flex-direction: column; align-items: center;">
        <span style="display: inline-block; padding: 0.5rem 1rem; background: rgba(255,255,255,0.1); border-radius: 999px; font-size: 0.8rem; font-weight: 700; margin-bottom: 1.5rem; text-transform: uppercase; letter-spacing: 1px; border: 1px solid rgba(255,255,255,0.2);">
            Trusted by 5,000+ Customers
        </span>
        <h1 style="font-size: 4rem; font-weight: 800; line-height: 1.1; margin-bottom: 1.5rem; letter-spacing: -2px;">
            Book Expert <span style="color: #60a5fa;">Local Services</span> in Seconds.
        </h1>
        <p style="font-size: 1.25rem; opacity: 0.9; margin-bottom: 2.5rem; line-height: 1.6; max-width: 600px;">
            From plumbing to professional cleaning, find the right expert for every job around your home or office.
        </p>
        <div style="display: flex; gap: 1rem; justify-content: center;">
            <a href="${pageContext.request.contextPath}/services" class="btn" style="background: var(--white); color: var(--primary); padding: 1rem 2.5rem; font-size: 1.1rem;">Explore Services</a>
            <a href="${pageContext.request.contextPath}/register" class="btn" style="border: 2px solid rgba(255,255,255,0.3); color: white; padding: 1rem 2.5rem; font-size: 1.1rem;">Join Now</a>
        </div>
    </div>
    
    <!-- Abstract Shapes for "WOW" effect -->
    <div style="position: absolute; right: -10%; top: -10%; width: 500px; height: 500px; background: rgba(255,255,255,0.05); border-radius: 50%;"></div>
    <div style="position: absolute; right: 5%; bottom: 5%; width: 300px; height: 300px; background: rgba(255,255,255,0.03); border-radius: 50%;"></div>
</div>

<!-- How it Works -->
<div style="padding: 6rem 10%; background: var(--white);">
    <div style="text-align: center; margin-bottom: 4rem;">
        <h2 style="font-size: 2.5rem; color: var(--dark); margin-bottom: 1rem;">How LSBS Works</h2>
        <p style="color: var(--secondary); max-width: 600px; margin: 0 auto;">Getting professional help has never been this easy.</p>
    </div>

    <div style="display: grid; grid-template-columns: repeat(3, 1fr); gap: 3rem;">
        <div style="text-align: center;">
            <div style="width: 70px; height: 70px; background: #eff6ff; color: var(--primary); border-radius: 20px; display: flex; align-items: center; justify-content: center; font-size: 1.5rem; font-weight: 800; margin: 0 auto 1.5rem;">1</div>
            <h3 style="margin-bottom: 1rem;">Find a Service</h3>
            <p style="color: var(--secondary); font-size: 0.95rem;">Browse our extensive catalog of verified local services.</p>
        </div>
        <div style="text-align: center;">
            <div style="width: 70px; height: 70px; background: #fef2f2; color: var(--danger); border-radius: 20px; display: flex; align-items: center; justify-content: center; font-size: 1.5rem; font-weight: 800; margin: 0 auto 1.5rem;">2</div>
            <h3 style="margin-bottom: 1rem;">Book a Slot</h3>
            <p style="color: var(--secondary); font-size: 0.95rem;">Select your preferred date and time that fits your schedule.</p>
        </div>
        <div style="text-align: center;">
            <div style="width: 70px; height: 70px; background: #ecfdf5; color: var(--success); border-radius: 20px; display: flex; align-items: center; justify-content: center; font-size: 1.5rem; font-weight: 800; margin: 0 auto 1.5rem;">3</div>
            <h3 style="margin-bottom: 1rem;">Get it Done</h3>
            <p style="color: var(--secondary); font-size: 0.95rem;">Relax while our expert professionals handle the rest.</p>
        </div>
    </div>
</div>

<!-- Testimonial Section -->
<div style="padding: 4rem 10%; background: #f8fafc; text-align: center;">
    <h2 style="font-size: 2.5rem; color: var(--dark); margin-bottom: 3rem;">What Our Customers Say</h2>
    <div style="display: grid; grid-template-columns: 1fr 1fr; gap: 2rem; max-width: 1000px; margin: 0 auto;">
        
        <!-- Testimonial 1 -->
        <div style="background: white; padding: 2rem; border-radius: 20px; box-shadow: var(--shadow); position: relative; text-align: left;">
            <div style="font-size: 3rem; color: #e2e8f0; position: absolute; top: 0.5rem; left: 1.5rem; font-family: serif; line-height: 1;">"</div>
            <p style="font-size: 1.05rem; font-style: italic; color: var(--secondary); margin-bottom: 1.5rem; position: relative; z-index: 1; margin-top: 1rem;">
                "LSBS completely changed how I manage my home repairs. The emergency plumber arrived within 30 minutes. Highly recommended!"
            </p>
            <div style="display: flex; align-items: center; gap: 1rem;">
                <div style="width: 45px; height: 45px; background: var(--primary); color: white; border-radius: 50%; display: flex; align-items: center; justify-content: center; font-weight: bold; font-size: 1.2rem;">
                    S
                </div>
                <div>
                    <h4 style="color: var(--dark); margin: 0; font-size: 1rem;">Sarah Jenkins</h4>
                    <p style="color: var(--secondary); font-size: 0.85rem; margin: 0;">Homeowner</p>
                </div>
            </div>
        </div>

        <!-- Testimonial 2 -->
        <div style="background: white; padding: 2rem; border-radius: 20px; box-shadow: var(--shadow); position: relative; text-align: left;">
            <div style="font-size: 3rem; color: #e2e8f0; position: absolute; top: 0.5rem; left: 1.5rem; font-family: serif; line-height: 1;">"</div>
            <p style="font-size: 1.05rem; font-style: italic; color: var(--secondary); margin-bottom: 1.5rem; position: relative; z-index: 1; margin-top: 1rem;">
                "Finding a reliable cleaner used to be a nightmare. Thanks to LSBS, I now have a spotless house every week without any hassle."
            </p>
            <div style="display: flex; align-items: center; gap: 1rem;">
                <div style="width: 45px; height: 45px; background: #10b981; color: white; border-radius: 50%; display: flex; align-items: center; justify-content: center; font-weight: bold; font-size: 1.2rem;">
                    M
                </div>
                <div>
                    <h4 style="color: var(--dark); margin: 0; font-size: 1rem;">Mark Stevenson</h4>
                    <p style="color: var(--secondary); font-size: 0.85rem; margin: 0;">Business Owner</p>
                </div>
            </div>
        </div>

    </div>
</div>

<!-- CTA Section -->
<div style="margin: 4rem 10%; background: var(--dark); border-radius: 30px; padding: 4rem; text-align: center; color: white;">
    <h2 style="font-size: 2.2rem; margin-bottom: 1.5rem;">Ready to simplify your life?</h2>
    <p style="opacity: 0.8; margin-bottom: 2.5rem; font-size: 1.1rem;">Join thousands of users who trust LSBS for their daily needs.</p>
    <a href="${pageContext.request.contextPath}/register" class="btn btn-primary" style="padding: 1.2rem 3rem; font-size: 1.1rem; border-radius: 999px;">Get Started for Free</a>
</div>

<jsp:include page="WEB-INF/views/common/footer.jsp" />
