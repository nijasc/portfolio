<script lang="ts">
    import { m } from '#i18n';
    import ProjectDetailModal from '#lib/components/home/projects/ProjectDetailModal.svelte';
    import type { Project } from '#api';
    import Title from '#lib/components/common/Title.svelte';

    const projects: Project[] = [
        {
            name: 'Hotaru: Energy diary',
            description: 'My first own iOS app available in the app store. From nothing to release',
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
                'Hotaru is an energy diary app i have made. ' +
                'The goal of this project was less to have a super unique app but rather going through ' +
                'the process of making one. From planning via development to the final polish and release. ' +
                "I've done it all by myself. I'm proud to say that it has become available in the app store at the " +
                "10.12.2026 and it even has a few downloads. The app is free and i'd be happy if you'd try it out. " +
                'In the process of making Hotaru it has become clear to me that the hard part is not the logic or ' +
                'coding but the apple guidelines, user experience and finding out what truly matters and which features ' +
                'are obsolete.',
            tags: ['SvelteKit', 'Capacitor', 'Kotlin', 'Spring boot', 'PostgreSQL', 'iOS']
        },
        {
            name: 'Portfolio website',
            thumbnailUrl: '/projects/portfolio/0.svg',
            description:
                'My personal portfolio, fully hand-coded without any kind of artificial intelligence. Based ' +
                'on my ktor-svelte library',
            githubUrl: 'https://github.com/nijasc/portfolio',
            websiteUrl: 'https://nilsschlegel.dev',
            imageUrls: ['/projects/portfolio/0.svg', '/projects/portfolio/1.png', '/projects/portfolio/2.png'],
            descriptionLong:
                "You're currently looking at this project. I have based it on my ktor-svelte library " +
                'to test its features and because i generally like the SvelteKit + Ktor stack. I really tried to design a ' +
                'sleek and modern web interface that is nice to use, as a backend engineer this is not an easy task for ' +
                "me but i wanted to proof to myself that i can do both. I'm writing this text during the development of the portfolio " +
                'and i have to say that it is fun to design and implement frontends even if i still have a lot left to learn.',
            tags: ['SvelteKit', 'Kotlin', 'Ktor', 'PostgreSQL']
        },
        {
            name: 'ktor-svelte',
            thumbnailUrl: '/projects/ktor-svelte/thumbnail.svg',
            description: 'Serve your SvelteKit build from Ktor on the same port as your API. One app, one JAR',
            githubUrl: 'https://github.com/nijasc/ktor-svelte',
            websiteUrl: 'https://nijasc.github.io/ktor-svelte/',
            imageUrls: ['/projects/ktor-svelte/thumbnail.svg'],
            descriptionLong:
                'The ktor-svelte library combines both of my most beloved frameworks, SvelteKit and Ktor. ' +
                "I've been using this stack for a while but it was a headache to setup the multi-module architecture, api client generation, " +
                "libraries etc... for each new project. That's why i made ktor-svelte, it generates the full project scaffold for me " +
                'exactly in the format i want. Another interesting part of this project is that i have ' +
                'tried a lot of new stuff around it, for example: release-please setup, publish to Maven & Gradle, more extensive CI/CD using GitHub actions and more. ' +
                'All of my projects have been based on this library after i have made it and it works really well for me.',
            tags: ['SvelteKit', 'Kotlin', 'Ktor', 'PostgreSQL']
        },
        {
            name: 'accumpa.ch redesign',
            thumbnailUrl: '/projects/accumpa/thumbnail.png',
            description: 'I fully redesigned the website of the accumpa GMBH to create a better online presence',
            websiteUrl: 'https://accumpa.ch/',
            imageUrls: ['/projects/accumpa/thumbnail.png'],
            descriptionLong:
                "I have been given the task to improve the online presence of the accumpa company. It's a small swiss-based company " +
                'that helps schools with digitalisation. This was a very unusual experience for me since i honestly never used WordPress before. ' +
                'With this project the problem was not making the website itself. The part that consumed the most time was deciding which content ' +
                'belongs on the website and which impression it might give the visitor.',
            tags: ['WordPress']
        },
        {
            name: 'Exam software pentest',
            thumbnailUrl: '/projects/exam-software/thumbnail.jpg',
            description:
                'I pentested a real exam software, found massive security issues and then reported them to the right place',
            imageUrls: ['/projects/exam-software/thumbnail.jpg'],
            descriptionLong:
                'Using dnSpyEx in a virtual machine i have successfully reverse engineered a real exam software ' +
                'that schools use. I was able to bypass anti-vm, anti-tampering and all of the checks it made on the system, ' +
                'in short: everything. I wrote a security report and gave it to the responsible people. At the time of writing ' +
                'this, i cannot publish the name or how exactly i have done it since the insecure version of the software might still get used. ' +
                'I really enjoyed the whole process, from finding the vulnerabilities to writing the report and discussing it. I really learned a lot.',
            tags: ['dnSpyEx', 'QEMU', 'Security']
        },
        {
            name: 'Homelab',
            thumbnailUrl: '/projects/homelab/thumbnail.png',
            description: 'Building, maintaining and upgrading my own homelab',
            imageUrls: ['/projects/homelab/thumbnail.png'],
            descriptionLong:
                'I cannot emphasize enough on how important i think it is to have as much digital freedom as possible. ' +
                "That's why i have my own little homelab featuring a NAS, Intel NUC and a AI-Server (256GB shared memory). Not only can i host my projects " +
                'there but it also offers quality of life applications such as Jellyfin. This is a real passion of mine and there is always something to improve or extend. ' +
                'Using Proxmox i have made multiple VMs that i can use for whatever i need them for.',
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
