<script lang="ts">
    import { m } from '#i18n';
    import ProjectDetailModal from '#lib/components/home/projects/ProjectDetailModal.svelte';
    import type { Project } from '#api';
    import Title from '#lib/components/common/Title.svelte';

    const projects: Project[] = [
        {
            name: m.projectsHotaruEnergyDiary(),
            description: m.projectsMyFirstOwnIos(),
            githubUrl: 'https://github.com/HotaruApp',
            websiteUrl: 'https://usehotaru.app/',
            thumbnailUrl: '/projects/hotaru/thumbnail.svg',
            imageUrls: [
                '/projects/hotaru/0.jpg',
                '/projects/hotaru/0.png',
                '/projects/hotaru/1.png',
                '/projects/hotaru/2.png',
                '/projects/hotaru/3.png',
                '/projects/hotaru/4.png',
                '/projects/hotaru/5.png',
                '/projects/hotaru/6.png',
                '/projects/hotaru/7.png'
            ],
            descriptionLong:
                m.projectsHotaruIsAnEnergy(),
            tags: ['SvelteKit', 'Capacitor', 'Kotlin', 'Spring boot', 'PostgreSQL', 'iOS']
        },
        {
            name: m.projectsPortfolioWebsite(),
            thumbnailUrl: '/projects/portfolio/0.svg',
            description:
                m.projectsMyPersonalPortfolioFully(),
            githubUrl: 'https://github.com/nijasc/portfolio',
            websiteUrl: 'https://nilsschlegel.dev',
            imageUrls: ['/projects/portfolio/0.svg', '/projects/portfolio/1.png', '/projects/portfolio/2.png'],
            descriptionLong:
                m.projectsYouReCurrentlyLooking(),
            tags: ['SvelteKit', 'Kotlin', 'Ktor', 'PostgreSQL']
        },
        {
            name: 'ktor-svelte',
            thumbnailUrl: '/projects/ktor-svelte/thumbnail.svg',
            description: m.projectsServeYourSveltekitBuild(),
            githubUrl: 'https://github.com/nijasc/ktor-svelte',
            websiteUrl: 'https://nijasc.github.io/ktor-svelte/',
            imageUrls: ['/projects/ktor-svelte/thumbnail.svg'],
            descriptionLong:
                m.projectsTheKtorSvelteLibrary(),
            tags: ['SvelteKit', 'Kotlin', 'Ktor', 'PostgreSQL']
        },
        {
            name: m.projectsAccumpaChRedesign(),
            thumbnailUrl: '/projects/accumpa/thumbnail.png',
            description: m.projectsIFullyRedesignedThe(),
            websiteUrl: 'https://accumpa.ch/',
            imageUrls: ['/projects/accumpa/thumbnail.png'],
            descriptionLong:
                m.projectsIHaveBeenGiven(),
            tags: ['WordPress']
        },
        {
            name: m.projectsExamSoftwarePentest(),
            thumbnailUrl: '/projects/exam-software/thumbnail.jpg',
            description:
                m.projectsIPentestedAReal(),
            imageUrls: ['/projects/exam-software/thumbnail.jpg'],
            descriptionLong:
                m.projectsUsingDnspyexInA(),
            tags: ['dnSpyEx', 'QEMU', 'Security']
        },
        {
            name: m.projectsHomelab(),
            thumbnailUrl: '/projects/homelab/thumbnail.png',
            description: m.projectsBuildingMaintainingAndUpgrading(),
            imageUrls: ['/projects/homelab/thumbnail.png'],
            descriptionLong:
                m.projectsICannotEmphasizeEnough(),
            tags: ['Proxmox', 'Intel NUC', 'NAS', 'Jellyfin', 'Dokploy', 'NGINX']
        }
    ];
</script>

<section class="flex flex-col nav-safe" id="projects">
    <Title index={7}>{m.projectsMyWork()}</Title>
    <div class="grid grid-cols-3 gap-4 w-full">
        {#each projects as project (project.name)}
            <div>
                <ProjectDetailModal {project} />
            </div>
        {/each}
    </div>
</section>
