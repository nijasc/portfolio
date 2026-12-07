<script>
    import { m } from '#i18n';
    import Title from '#lib/components/common/Title.svelte';
</script>

<section id="about-me" class="nav-safe">
    <Title index={3}>{m.aboutMeMilestones()}</Title>

    <ul class="timeline timeline-vertical mt-4">
        <li>
            <hr class="bg-primary" />
            <div class="timeline-start timeline-box">{m.aboutMeBornInStephanshornSt()}</div>
            <div class="timeline-middle">10.07.2008</div>
            <hr class="bg-primary" />
        </li>
        <li>
            <hr class="bg-primary" />
            <div class="timeline-middle">2014</div>
            <div class="timeline-end timeline-box">{m.aboutMeStartPrimaryEducation()}</div>
            <hr class="bg-primary" />
        </li>
        <li>
            <hr class="bg-primary" />
            <div class="timeline-start timeline-box">{m.aboutMeStartSecondaryEducation()}</div>
            <div class="timeline-middle">2020</div>
            <hr class="bg-primary" />
        </li>
        <li>
            <hr class="bg-primary" />
            <div class="timeline-middle">2023</div>
            <div class="timeline-end timeline-box">
                {m.aboutMeStartApprenticeshipAsA()}
            </div>
            <hr class="bg-primary" />
        </li>
        <li>
            <hr class="bg-primary" />
            <div class="timeline-start timeline-box">{m.aboutMeSwitchToBuhlerGroup()}</div>
            <div class="timeline-middle">2026</div>
            <hr class="bg-primary" />
        </li>
        <li>
            <hr />
            <div class="timeline-middle">2027</div>
            <div class="timeline-end timeline-box">{m.aboutMeParticipatingInSwissskillsIndustry()}</div>
            <hr />
        </li>
        <li>
            <hr />
            <div class="timeline-start timeline-box">{m.aboutMeEndApprenticeship()}</div>
            <div class="timeline-middle">2028</div>
            <hr />
        </li>
        <li>
            <hr />
            <div class="timeline-middle">2028</div>
            <div class="timeline-end timeline-box">{m.aboutMeStartMilitaryService()}</div>
        </li>
    </ul>
</section>
