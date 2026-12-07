<script lang="ts">
    import { m } from '#i18n';
    import { modal } from '#lib/ktor-svelte/modal.ts';
    import { icons } from '#lib/ktor-svelte/icons.ts';
    import GitHubIcon from '#lib/custom-icons/GitHubIcon.svelte';
    import Icon from '#icon';
    import type { Project } from '#api';

    interface Props {
        project: Project;
    }

    const detailModal = modal({
        closeOnBackdrop: false
    });

    let { project }: Props = $props();

    async function openModal() {
        await detailModal.open();
    }
</script>

<div
    role="button"
    class="p-4 h-full shadow bg-base-200 cursor-pointer rounded-box border border-base-300 flex flex-col hover:scale-105 transition-all duration-400"
    onclick={openModal}
>
    <img
        class="h-64 rounded-box object-fit object-top-left w-full"
        alt={project.name + ' preview'}
        src={project.thumbnailUrl}
    />
    <p class="mt-4">{project.name}</p>
    <span class="divider my-0"></span>
    <p class="text-base-content/80 text-sm">{project.description}</p>
    <div class="grow"></div>
    <div class="flex flex-row space-x-2 justify-end mt-2">
        {#if project.githubUrl}
            <a target="_blank" class="btn btn-neutral btn-sm" href={project.githubUrl}>
                <GitHubIcon size={16} />
            </a>
        {/if}
        {#if project.websiteUrl}
            <a target="_blank" class="btn btn-neutral btn-sm" href={project.websiteUrl}>
                <Icon size={16} name={icons.Link?.name} />
            </a>
        {/if}
    </div>
</div>

<dialog class="modal" use:detailModal.attach>
    <div class="modal-box space-x-4 flex flex-row shadow bg-base-200 h-128 border-base-300 border max-w-3xl w-full">
        <div class="carousel carousel-vertical rounded-box h-full w-full">
            {#each project.imageUrls as img (img)}
                <img
                    class="h-fit carousel-item rounded-box object-fit object-top-left w-full"
                    alt={project.name + ' preview'}
                    src={img}
                />
            {/each}
        </div>
        <div class="flex flex-col space-y-2 overflow-hidden h-full w-full">
            <p class="text-xl">{project.name}</p>
            <span class="divider my-0 py-0"></span>
            <p class="h-full overflow-auto">{project.descriptionLong}</p>
            <div class="grow"></div>
            <div class="flex flex-row justify-end flex-wrap space-x-2 space-y-2">
                {#each project.tags as badge (badge)}
                    <span class="badge badge-primary">{badge}</span>
                {/each}
            </div>
            <div class="flex flex-row justify-end space-x-2">
                {#if project.githubUrl}
                    <a target="_blank" class="btn btn-neutral" href={project.githubUrl}>
                        <GitHubIcon size={16} />
                        <span>{m.projectDetailModalGithub()}</span>
                    </a>
                {/if}
                {#if project.websiteUrl}
                    <a target="_blank" class="btn btn-neutral" href={project.websiteUrl}>
                        <Icon size={16} name={icons.Link?.name} />
                        <span>{m.projectDetailModalVisit()}</span>
                    </a>
                {/if}
                <button class="btn btn-primary" onclick={() => detailModal.close()}>{m.projectDetailModalOkay()}</button>
            </div>
        </div>
    </div>
</dialog>
